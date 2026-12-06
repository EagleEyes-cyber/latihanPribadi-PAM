package id.ac.itera.laporkampus

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.ui.daftarLaporanContoh
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.TAB
import id.ac.itera.laporkampus.nav.pindahTab
import id.ac.itera.laporkampus.ui.DaftarScreen
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.LayarAsisten
import id.ac.itera.laporkampus.ui.LayarDetail
import id.ac.itera.laporkampus.ui.LayarProfil
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.platform.kunciGemini
import id.ac.itera.laporkampus.ui.AsistenViewModel

@Composable
fun App(driverFactory: DriverFactory) = MaterialTheme {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val sumber = remember { SumberLaporanOffline(db, LaporanApi(buatClient())) }
    LaunchedEffect(Unit) {
        if (db.laporanQueries.semua().executeAsList().isEmpty()) {
            daftarLaporanContoh.forEach { laporan ->
                val statusStr = when (laporan.status) {
                    is StatusLaporan.Baru -> "Baru"
                    is StatusLaporan.Diproses -> "Diproses"
                    is StatusLaporan.Selesai -> "Selesai"
                    is StatusLaporan.Ditolak -> "Ditolak"
                }
                val petugasStr = (laporan.status as? StatusLaporan.Diproses)?.petugas
                db.laporanQueries.simpan(
                    id = laporan.id.toLong(),
                    judul = laporan.judul,
                    lokasi = laporan.lokasi,
                    status = statusStr,
                    petugas = petugasStr
                )
            }
        }
    }

    LaporKampusApp(db, sumber)
}

@Composable
fun LaporKampusApp(
    db: LaporKampusDb,
    sumber: SumberLaporanOffline
) {
    val nav = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val entry by nav.currentBackStackEntryAsState()
                TAB.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination
                            ?.hasRoute(tab.rute::class) == true,
                        onClick = { pindahTab(nav, tab.rute) },
                        icon = { Icon(tab.ikon, contentDescription = null) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding)
        ) {
            composable<RuteBeranda> {
                DaftarScreen(
                    vm = viewModel { DaftarViewModel(sumber) },
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel(key = "detail_$id") { DetailViewModel(id, sumber) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state = state,
                    kembali = { nav.popBackStack() }
                )
            }
            composable<RuteForm> { entry ->
                val berandaEntry = remember(entry) { nav.getBackStackEntry<RuteBeranda>() }
                val daftarVm: DaftarViewModel = viewModel(viewModelStoreOwner = berandaEntry) {
                    DaftarViewModel(sumber)
                }
                FormLaporanScreen(
                    vm = viewModel { FormLaporanViewModel(sumber, db) },
                    selesai = { nav.popBackStack() },
                    terkirim = {
                        daftarVm.segarkan()
                        nav.popBackStack()
                    }
                )
            }
            composable<RuteAsisten> {
                val asisten = remember {
                    val kunci = kunciGemini()
                    if (kunci.isNotBlank()) AsistenGemini(buatClient(), kunci) else AsistenPalsu()
                }
                LayarAsisten(
                    vm = viewModel { AsistenViewModel(asisten) },
                    onPakaiSaran = { saran ->
                        db.drafQueries.simpanDraf(
                            judul = "${saran.kategori} (${saran.urgensi})",
                            lokasi = saran.gedung
                        )
                        nav.navigate(RuteForm)
                    }
                )
            }
            composable<RuteProfil> {
                LayarProfil()
            }
        }
    }
}