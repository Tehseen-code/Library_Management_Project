package com.tehseen.librarymanagementproject.core

import com.tehseen.librarymanagementproject.models.LibraryItem
import com.tehseen.librarymanagementproject.models.Member

class Library {
    // HashMaps for managing data
    private val itemsById = HashMap<String, LibraryItem>()
    private val itemsByCategory = HashMap<String, MutableList<LibraryItem>>()
    private val members = HashMap<String, Member>()
    private val borrowedItems = HashMap<String, MutableList<String>>() // memberId → list of item IDs

    // Add items to inventory
    fun addItem(item: LibraryItem, category: String) {
        // Add in itemsById
        itemsById[item.id] = item

        // Add in itemsByCategory
        val categoryItems = itemsByCategory.getOrPut(category) { mutableListOf() }
        categoryItems.add(item)
    }
    // Register new members
    fun registerMember(member: Member) {
        members[member.getMemberId()] = member
    }

    // Borrow Item
    fun borrowItem(memberId: String, itemId: String): Boolean {
        val member = members[memberId]
        val item = itemsById[itemId]

        if (member != null && item != null && item.isAvailable) {
            val success = member.borrowItem(item)
            if (success) {
                val borrowed = borrowedItems.getOrPut(memberId) { mutableListOf() }
                borrowed.add(itemId)
                return true
            }
        }
        return false
    }

    // Return Item
    fun returnItem(memberId: String, itemId: String): Boolean {
        val member = members[memberId]
        val item = itemsById[itemId]

        if (member != null && item != null) {
            val success = member.returnItem(item)
            if (success) {
                borrowedItems[memberId]?.remove(itemId)
                return true
            }
        }
        return false
    }

    fun searchByTitle(title: String): List<LibraryItem> {
        return itemsById.values.filter { it.title.contains(title, ignoreCase = true) }
    }

    fun searchByCategory(category: String): List<LibraryItem> {
        return itemsByCategory[category] ?: emptyList()
    }

    fun searchByAvailability(isAvailable: Boolean): List<LibraryItem> {
        return itemsById.values.filter { it.isAvailable == isAvailable }
    }

    //  Show Members
    fun listMembers(): List<Member> = members.values.toList()

    //  Show All Items
    fun listAllItems(): List<LibraryItem> = itemsById.values.toList()


}