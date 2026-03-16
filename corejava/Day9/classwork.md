
**************************************
## demo - List 
* add() , size , toString
* add() --
* get()  --
* set()	---
* remove() 
* contains()
* indexOf() , lastIndexOf() 
* ListIterator -- Bi-directional traversal (Both)
* clear() 
* Collections.addAll() 
* sort() (natural ordering )
* Collections.shuffle()
* StringComparator
* Collections.sort()


## demo02 - List (of Book) ( id , name , subject , price ) 
*List<Book> list = new ArrayList<>();
* Collections.addAll() 
    ```java
    new Book(4, "The Alchemist", "Novel", 493.23),
    new Book(1, "The Archer", "Novel", 723.53),
    new Book(5, "The Fountainhead", "Novel", 652.73),
    new Book(2, "Atlas Shrugged", "Novel", 872.94),
    new Book(6, "Harry Potter", "Novel", 423.68),
    new Book(3, "Lord of Rings", "Novel", 621.53)
    ```
* random access -- get() ( int index = 3 ) 
* Bidirectional traversal using listIterator (REV) 
* note : // searching -- find given element -- indexOf(), lastIndexOf(), contains(), remove(obj)
		//	to function these methods correctly, the element class (like Book) must have overridden equals() method
		//	and equals() should compare on desired fields (like id).
* indexOf() -- needs equals() method to be overridden in Book class.(int id=5) 
* Collections.sort(list); 
* BookNameComparator --
* BookPriceComparator -- 
* Collections.max() 	

## demo03 - Fail-fast Iterator vs Fail-safe Iterator(use iterator , separate main) 
* `List-ArrayList<Integer>`(use List) 
* `CopyOnWriteArrayList<Integer>`

## demo04 - List Traversal (Imp use separate classes )
* for-each loop (Since Java 1.2) ( works for all Collections) 
* Using Iterator (Since Java 1.2) ( works for all Collections) (list) (FWD)
* For loop(works for all List) 
* Using Enumeration (Since Java 1.0)(Vector)
* Lambda

## demo05 - Vector vs ArrayList (IMP : use separate indiv classes) (refer directly)
*// Vector (from 1.0) is Synchronized/Thread-safe (like StringBuffer)
// ArrayList (from 1.2) is Non-Synchronized/Not Thread-safe (like StringBuilder)
* capacity()
* size()
* Collections.synchronizedList() // (create arrayList from List)
////list --> Synchronized/Thread-safe 
// Collections.synchronizedList() creates a synchronization wrapper on given list
// "list" is synchronized.

## demo6 - Stack



## demo01 - Queue
* FIFO - Queue as (String) --ArrayDeque/LinkedList
    * offer() -- add 
    * poll()  -- remove 
    * peek()  -- element 

## demo02 - Deque
#Deque<Integer> q = new ArrayDeque<>() 
* Deque as Stack
    * offerFirst()
    * pollFirst()
    * peekFirst() *
* Deque as Queue
    * offerLast()
    * pollFirst()
    * peekFirst() *
