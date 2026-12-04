package id.ac.itera.laporkampus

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
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.buatClient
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

private val sumber = SumberLaporanJaringan(LaporanApi(buatClient()))

@Composable
fun App() = MaterialTheme {
    LaporKampusApp()
}

@Composable
fun LaporKampusApp() {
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
                    vm = viewModel { FormLaporanViewModel(sumber) },
                    selesai = { nav.popBackStack() },
                    terkirim = {
                        daftarVm.muat()
                        nav.popBackStack()
                    }
                )
            }
            composable<RuteAsisten> {
                LayarAsisten()
            }
            composable<RuteProfil> {
                LayarProfil()
            }
        }
    }
}