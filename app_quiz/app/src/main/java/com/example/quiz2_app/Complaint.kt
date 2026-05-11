package com.example.quiz2_app

data class Complaint(
    var id:String="",
    var studentName:String="",
    var rollNo:String="",
    var title:String="",
    var category:String="",
    var priority:String="",
    var description:String="",
    var status:String="Pending",
    var date:String=""
)