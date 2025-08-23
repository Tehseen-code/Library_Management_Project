package com.tehseen.librarymanagementproject.models

class Magazine(
    id: String,
    title: String,
    val issueNumber: Int,
    val publisher: String
) : LibraryItem(id, title) {

    override fun getItemType(): String = "Magazine"


    override fun calculateLateFee(daysLate: Int): Double =
        if (daysLate <= 0) 0.0 else daysLate * 0.25


    override fun displayInfo(): String =
        super.displayInfo() + " | Issue: ${issueNumber} | Publisher: ${publisher}"
}