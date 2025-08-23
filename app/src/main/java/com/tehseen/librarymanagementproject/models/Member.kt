package com.tehseen.librarymanagementproject.models

class Member(
    private val memberId: String,
    private var name: String,
    private var email: String
) {
    private val borrowedItems = mutableListOf<LibraryItem>()


    // ----- Getters (controlled access) -----
    fun getMemberId(): String = memberId
    fun getName(): String = name
    fun getEmail(): String = email


    // ----- Setters with validation -----
    fun setName(newName: String): Boolean {
        val cleaned = newName.trim()
        return if (cleaned.isNotEmpty()) {
            name = cleaned
            true
        } else false
    }


    fun setEmail(newEmail: String): Boolean {
        val cleaned = newEmail.trim()
        return if (EMAIL_REGEX.matches(cleaned)) {
            email = cleaned
            true
        } else false
    }


    // ----- Borrow / Return -----
    fun borrowItem(item: LibraryItem): Boolean {
        if (!item.isAvailable) return false
        borrowedItems.add(item)
        item.isAvailable = false
        return true
    }


    fun returnItem(item: LibraryItem): Boolean {
        val removed = borrowedItems.remove(item)
        if (removed) item.isAvailable = true
        return removed
    }


    fun getBorrowedItems(): List<LibraryItem> = borrowedItems.toList()


    fun calculateTotalLateFees(daysLate: Int): Double {
        if (daysLate <= 0) return 0.0
        return borrowedItems.sumOf { it.calculateLateFee(daysLate) }
    }


    override fun toString(): String =
        "Member(id=${memberId}, name=${name}, email=${email}, borrowed=${borrowedItems.size})"


    companion object {
        private val EMAIL_REGEX =
            Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
    }
}