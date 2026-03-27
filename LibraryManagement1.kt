import java.util.*

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    var isIssued: Boolean = false
)

class Library {
    private val books = mutableListOf<Book>()
    private var bookIdCounter = 1

    fun addBook(title: String, author: String) {
        val book = Book(bookIdCounter++, title, author)
        books.add(book)
        println(" Book added successfully with ID: ${book.id}")
    }

    fun viewBooks() {
        println("\n--- Book List ---")
        if (books.isEmpty()) {
            println("No books available")
            return
        }

        for (book in books) {
            val status = if (book.isIssued) "Issued" else "Available"
            println("ID: ${book.id}, Title: ${book.title}, Author: ${book.author}, Status: $status")
        }
    }

    fun issueBook(bookId: Int) {
        val book = books.find { it.id == bookId }

        if (book != null) {
            if (!book.isIssued) {
                book.isIssued = true
                println("Book issued successfully!")
            } else {
                println(" Book already issued")
            }
        } else {
            println(" Book not found")
        }
    }

    fun returnBook(bookId: Int) {
        val book = books.find { it.id == bookId }

        if (book != null) {
            if (book.isIssued) {
                book.isIssued = false
                println(" Book returned successfully!")
            } else {
                println(" Book was not issued")
            }
        } else {
            println(" Book not found")
        }
    }
}

fun main() {
    val library = Library()
    val scanner = Scanner(System.`in`)

    while (true) {
        println(
            """
            |====== LIBRARY MANAGEMENT SYSTEM ======
            |1. Add Book
            |2. View Books
            |3. Issue Book
            |4. Return Book
            |5. Exit
            |Enter your choice:
            """.trimMargin()
        )

        when (scanner.nextInt()) {
            1 -> {
                print("Enter Book Title: ")
                val title = scanner.next()
                print("Enter Author Name: ")
                val author = scanner.next()
                library.addBook(title, author)
            }

            2 -> library.viewBooks()

            3 -> {
                print("Enter Book ID: ")
                val id = scanner.nextInt()
                library.issueBook(id)
            }

            4 -> {
                print("Enter Book ID: ")
                val id = scanner.nextInt()
                library.returnBook(id)
            }

            5 -> {
                println("Exiting system...")
                break
            }

            else -> println(" Invalid choice")
        }
    }
}