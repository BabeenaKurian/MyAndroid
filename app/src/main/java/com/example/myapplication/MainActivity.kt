        package com.example.myapplication

        import android.os.Bundle
        import androidx.activity.ComponentActivity
        import androidx.activity.compose.setContent
        import androidx.activity.enableEdgeToEdge
        import androidx.compose.foundation.layout.fillMaxSize
        import androidx.compose.foundation.layout.padding
        import androidx.compose.foundation.lazy.LazyColumn
        import androidx.paging.compose.collectAsLazyPagingItems
        import androidx.compose.material3.CircularProgressIndicator
        import androidx.compose.material3.Scaffold
        import androidx.compose.material3.Text
        import androidx.compose.runtime.Composable
        import androidx.compose.runtime.collectAsState
        import androidx.compose.runtime.getValue
        import androidx.compose.ui.Modifier
        import androidx.compose.ui.tooling.preview.Preview
        import com.example.myapplication.presentation.PostViewModel
        import com.example.myapplication.ui.theme.MyApplicationTheme
        import dagger.hilt.android.AndroidEntryPoint
        import androidx.hilt.navigation.compose.hiltViewModel
        import androidx.paging.LoadState
        import androidx.paging.compose.collectAsLazyPagingItems
        import com.example.myapplication.presentation.UserViewModel

        @AndroidEntryPoint
        class MainActivity : ComponentActivity() {
            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)
                enableEdgeToEdge()
                setContent {
                    MyApplicationTheme {
                            PostScreen()
                        }
                }
            }
        }

        @Composable
        fun Greeting(name: String, modifier: Modifier = Modifier) {
            Text(
                text = "Hello $name!",
                modifier = modifier
            )
        }

        @Preview(showBackground = true)
        @Composable
        fun GreetingPreview() {
            MyApplicationTheme {
                Greeting("Android")
            }
        }

        @Composable
        fun PostScreen(
            viewModel: UserViewModel = hiltViewModel()
        ) {

                val stateFlow by viewModel.stateFlow.collectAsState()
                when{
                    stateFlow.isLoading -> CircularProgressIndicator()
                    stateFlow.error !=null -> Text(text = stateFlow.error.toString())
                    else -> stateFlow.user?.FullName?.let { Text(text = it) }

                }


       /*     val posts = viewModel.posts.collectAsLazyPagingItems()

            LazyColumn {
                items(posts.itemCount) { index ->
                    val post = posts[index]
                    post?.let {
                        Text(text = it.title)
                    }
                }

                posts.apply {
                    when {
                        loadState.append is LoadState.Loading -> {
                            item {
                                CircularProgressIndicator()
                            }
                        }
                    }
                }
            }*/
        }
       /*     val stateFlow by viewModel.stateFlow.collectAsState()
         when{
             stateFlow.isLoading -> CircularProgressIndicator()
             stateFlow.error !=null -> Text(text = stateFlow.error.toString())
             else -> LazyColumn {
                 items(stateFlow.post){
                         post -> Text(text = post.title)
                 }
             }
         }*/
