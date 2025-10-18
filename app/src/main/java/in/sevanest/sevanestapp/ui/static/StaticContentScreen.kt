package `in`.sevanest.sevanestapp.ui.static

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import `in`.sevanest.sevanestapp.ui.static.viewmodel.StaticContentViewModel
import `in`.sevanest.sevanestapp.ui.static.viewmodel.StaticContentViewModelFactory
import `in`.sevanest.sevanestapp.ui.static.viewmodel.StaticContentUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaticContentScreen(
    page: String
) {
    val context = LocalContext.current
    val staticContentViewModel: StaticContentViewModel = viewModel(factory = StaticContentViewModelFactory(context))
    val staticContentState by staticContentViewModel.staticContentState.collectAsState()

    LaunchedEffect(page) {
        staticContentViewModel.fetchStaticContent(page)
    }

    Scaffold(
        topBar = { TopAppBar(title = { 
            if (staticContentState is StaticContentUIState.Success) {
                Text((staticContentState as StaticContentUIState.Success).content.title)
            }
        }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (staticContentState) {
                is StaticContentUIState.Loading -> {
                    CircularProgressIndicator()
                }
                is StaticContentUIState.Success -> {
                    val content = (staticContentState as StaticContentUIState.Success).content
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(text = content.content)
                    }
                }
                is StaticContentUIState.Error -> {
                    val message = (staticContentState as StaticContentUIState.Error).message
                    Text(text = message)
                }
            }
        }
    }
}