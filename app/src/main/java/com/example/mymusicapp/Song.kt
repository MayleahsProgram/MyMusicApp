package com.example.mymusicapp

import android.util.Log

class Song (
    songName: String,
    songArtist: String,
    songYear: Int,
    songDuration: String
    ){
    var name : String = ""
    var artist : String = ""
    var year : Int = 0
    var duration : String = ""

    init{
        name= songName
        artist= songArtist
        year= songYear
        duration= songDuration
    }

    //function to play a song
     fun Play(){
         Log.v("Song","$name is playing")

    }
    //function to pause a song
    fun Pause(){
        Log.v("Song","$name is paused")

    }
    //function to stop a song
    fun Stop(){
        Log.v("Song","$name is stopped")

    }
    //function to favourite a song
    fun Favourite():Boolean{
        Log.v("Song","$name is favourited")
        return true

    }
}
