package com.tehseen.librarymanagementproject.models

class Book(
    id: String,
    title: String,
    val author: String,
    val isbn: String,
    val pages: Int
) : LibraryItem(id, title) {


    override fun getItemType(): String = "Book"


    override fun calculateLateFee(daysLate: Int): Double =
        if (daysLate <= 0) 0.0 else daysLate * 0.50


    override fun displayInfo(): String =
        super.displayInfo() + " | Author: ${author} | ISBN: ${isbn} | Pages: ${pages}"
}