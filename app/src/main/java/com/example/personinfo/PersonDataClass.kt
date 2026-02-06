package com.example.personinfo

import android.telephony.ims.SipDetails

data class Person(
    val title : String,
    val details: String,
    val imageRes : Int
)

fun getPersonDetail() : List<Person>{
    return listOf<Person>(
        Person("Full Stack Development","From Backend to Frontend", R.drawable.ic_launcher_foreground),
        Person("Devops","Deployment, CI, CD etc", R.drawable.ic_launcher_background),
        Person("AI & ML", "Basic Artificial Intelligence",R.drawable.ic_launcher_foreground),
        Person("Programming","Learn Different Languages",R.drawable.ic_launcher_background),
        Person("Full Stack Development","From Backend to Frontend", R.drawable.ic_launcher_foreground),
        Person("Devops","Deployment, CI, CD etc", R.drawable.ic_launcher_background),
        Person("AI & ML", "Basic Artificial Intelligence",R.drawable.ic_launcher_foreground),
        Person("Programming","Learn Different Languages",R.drawable.ic_launcher_background),
        Person("Full Stack Development","From Backend to Frontend", R.drawable.ic_launcher_foreground),
        Person("Devops","Deployment, CI, CD etc", R.drawable.ic_launcher_background),
        Person("AI & ML", "Basic Artificial Intelligence",R.drawable.ic_launcher_foreground),
        Person("Programming","Learn Different Languages",R.drawable.ic_launcher_background)
    )
}