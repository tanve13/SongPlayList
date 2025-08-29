package com.tanveer.songplaylist

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tanveer.songplaylist.model.Song
import com.tanveer.songplaylist.ui.theme.MyMusicPlayerUI
import com.tanveer.songplaylist.ui.theme.SimpleMusicPlayerUI
import com.tanveer.songplaylist.ui.theme.SongPlayListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val mySong = Song(
            title = "Tere Liye",
            artist = "Atif Aslam",
            audioResId = R.raw.tereliye,         // put this mp3 in res/raw/
            albumArtResId = R.drawable.albumart  // put image in res/drawable/
        )

        mediaPlayer = MediaPlayer.create(this, mySong.audioResId)

        setContent {
            MyMusicPlayerUI(song = mySong, mediaPlayer = mediaPlayer)
        }

    }
    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer.release()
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
    SongPlayListTheme {
    }
}