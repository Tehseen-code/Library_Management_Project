package com.tehseen.librarymanagementproject.models

class DVD(
    id: String,
    title: String,
    val director: String,
    val duration: Int, // minutes
    val genre: String
): LibraryItem(id, title)  {
    override fun getItemType(): String = "DVD"


    override fun calculateLateFee(daysLate: Int): Double =
        if (daysLate <= 0) 0.0 else daysLate * 1.00


    override fun displayInfo(): String =
        super.displayInfo() + " | Director: ${director} | Duration: ${duration} min | Genre: ${genre}"
}
