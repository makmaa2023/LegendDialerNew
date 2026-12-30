package com.legenddialer.features.personhistory.data
data class PersonProfile(val id:String,val name:String,val phones:List<String>=emptyList(),val nickname:String="",val relationType:String="",val colorName:String="",val preferredSim:Int=0,val importance:Int=0,val hidden:Boolean=false,val locked:Boolean=false,val createdAt:Long=System.currentTimeMillis())
data class PersonMemory(val id:String,val personId:String,val type:String,val text:String,val dueAt:Long=0L,val done:Boolean=false,val important:Boolean=false,val createdAt:Long=System.currentTimeMillis())
data class PersonCallNote(val id:String,val personId:String,val callTime:Long,val mood:String="",val note:String="",val category:String="",val important:Boolean=false)
