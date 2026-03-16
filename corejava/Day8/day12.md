# Core Java

## Generic Programming

### Generic Methods
* Generic methods are used to implement generic algorithms.
* Example:
    ```Java
    // non type-safe
    void printArray(Object[] arr) {
        for(Object ele : arr)
            System.out.println(ele);
        System.out.println("Number of elements printed: " + arr.length);
    }
    ```
    ```Java
    // type-safe
    <T> void printArray(T[] arr) {
        for(T ele : arr)
            System.out.println(ele);
        System.out.println("Number of elements printed: " + arr.length);
    }
    ```
    ```Java
    String[] arr1 = { "John", "Dagny", "Alex" };
    printArray(arr1); // printArray<String> -- String type is inferred

    Integer[] arr2 = { 10, 20, 30 };
    printArray(arr2); // printArray<Integer> -- Integer type is inferred
    ```

### Generics Limitations
1. Cannot instantiate generic types with primitive Types. Only reference types are allowed.
    ```Java
    ArrayList<Integer> list = new ArrayList<Integer>(); // okay
    ArrayList<int> list = new ArrayList<int>(); // compiler error 
    ```
2. Cannot create instances of Type parameters.
    ```Java
    Integer i = new Integer(11); // okay
    T obj = new T(); // error
    ```
3. Cannot declare static fields with generic type parameters.
    ```Java
    class Box<T> {
        private T obj; // okay
        private static T object; // compiler error
        // ...
    }
    ```
4. Cannot Use casts or instanceof with generic Type params.
    ```Java
    if(obj instanceof T) {  // compiler error
        newobj = (T)obj;    // compiler error
    }
    ```
5. Cannot Create arrays of generic parameterized Types
    ```Java
    T[] arr = new T[5]; // compiler error
    ```
6. Cannot create, catch, or throw Objects of Parameterized Types
    ```Java
    throw new T(); // compiler error

    try {
        // ...
    } catch(T ex) { // compiler error
        // ...
    }
    ```
7. Cannot overload a method just by changing generic type. Because after erasing/removing the type param, if params of two methods are same, then it is not allowed.
    ```Java
    public void printBox(Box<Integer> b) {
        // ...
    }
    public void printBox(Box<String> b) { // compiler error
        // ...
    }
    ```

### Type erasure
* The generic type information is erased (not maintained) at runtime (in JVM). `Box<Integer>` and `Box<Double>` both are internally (JVM level) treated as Box objects. The field "T obj" in Box class, is treated as "Object obj".
* Because of this method overloading with genric type difference is not allowed.
    ```Java
    void printBox(Box<Integer> b) { ... }
        // void printBox(Box b) { ... } <-- In JVM
    void printBox(Box<Double> b) { ... } //compiler error
        // void printBox(Box b) { ... } <-- In JVM
    ```


### Generic Interfaces
* Interface is standard/specification.
    ```Java
    // Comparable is pre-defined interface -- non-generic till Java 1.4
    interface Comparable {
        int compareTo(Object obj);
    }
    class Person implements Comparable {
        // ...
        public int compareTo(Object obj) {
            Person other = (Person)obj; // down-casting
            // compare "this" with "other" and return difference
        }
    }
    class Program {
        public static void main(String[] args) {
            Person p1 = new Person("James Bond", 50);
            Person p2 = new Person("Ironman", 45);
            int diff = p1.compareTo(p2);
            if(diff == 0)
                System.out.println("Both are same");
            else if(diff > 0)
                System.out.println("p1 is greater than p2");
            else //if(diff < 0)
                System.out.println("p1 is less than p2");
            
            diff = p2.compareTo("Superman"); // will fail at runtime with ClassCastException (in down-casting)
        }
    }
    ```
* Generic interface has type-safe methods (arguments and/or return-type).
    ```Java
    // Comparable is pre-defined interface -- generic since Java 5.0
    interface Comparable<T> {
        int compareTo(T obj);
    }
    class Person implements Comparable<Person> {
        // ...
        public int compareTo(Person other) {
            // compare "this" with "other" and return difference


        }
    }
    class Program {
        public static void main(String[] args) {
            Person p1 = new Person("James Bond", 50);
            Person p2 = new Person("Ironman", 45);
            int diff = p1.compareTo(p2);
            if(diff == 0)
                System.out.println("Both are same");
            else if(diff > 0)
                System.out.println("p1 is greater than p2");
            else //if(diff < 0)
                System.out.println("p1 is less than p2");
            
            diff = p2.compareTo("Superman"); // compiler error
        }
    }
    ```

#### Comparable<>
* Standard for comparing the current object to the other object.
* Also referred as "Natural Ordering" for the class.
* Has single abstract method `int compareTo(T other);`
* In java.lang package.
* Used by various methods like Arrays.sort(Object[]), ...
    ```Java
    // pre-defined interface
    interface Comparable<T> {
        int compareTo(T other);
    }
    ```
    ```Java
    class Employee implements Comparable<Employee> {
        private int empno;
        private String name;
        private int salary;
        // ...
        public int compareTo(Employee other) {
            int diff = this.empno - other.empno;
            return diff;
        }
    }
    ```
    ```Java
    Employee e1 = new Employee(2, "Sarang", 50000);
    Employee e2 = new Employee(1, "Nitin", 40000);
    int diff = e1.compareTo(e2);
    ```
    ```Java
    Employee[] arr = { ... };
    Arrays.sort(arr);
    for(Employee e:arr)
        System.out.println(e);
    ```

#### Comparator<>
* Standard for comparing two (other) objects.
* Has single abstract method `int compare(T obj1, T obj2);`
* In java.util package.
* Used by various methods like Arrays.sort(T[], comparator), ...

    ```Java
    // pre-defined interface
    interface Comparator<T> {
        int compare(T obj1, T obj2);
    }
    ```

    ```Java
    class EmployeeSalaryComparator implements Comparator<Employee> {
        @Override
        public int compare(Employee e1, Employee e2) {
            if(e1.getSalary() == e2.getSalary())
                return 0;
            if(e1.getSalary() > e2.getSalary())
                return +1;
            return -1;
        }
    }
    ```

#### Multi-level sorting
```Java
class Employee implements Comparable<Employee> {
    private int empno;
    private String name;
    private String designation;
    private int department;
    private int salary;
    // ...
}
```

```Java
// Multi-level sorting -- 1st level: department, 2nd level: designation, 3rd level: salary(int)
class CustomComparator implements Comparator<Employee> {
    public int compare(Employee e1, Employee e2) {
        int diff = e1.getDepartment().compareTo(e2.getDepartment());
        if(diff == 0)
            diff = e1.getDesignation().compareTo(e2.getDesignation());
        if(diff == 0)
            diff = e1.getSalary() - e2.getSalary();
        return diff;
    }
}
```

```Java
Employee[] arr = { ... };
Arrays.sort(arr, new CustomComparator());
// ...
```

## Java Collection Framework
* Collection framework is Library of reusable data structure classes that is used to develop application.
* Main purpose of collection framework is to manage data/objects in RAM efficiently.
* Collection framework was introduced in Java 1.2 and type-safe implementation is provided in 5.0 (using generics).
* java.util package.
* Java collection framework provides
    * Interfaces -- defines standard methods for the collections.
    * Implementations -- classes that implements various data stuctures.
    * Algorithms -- helper methods like searching, sorting, ...

### Collection Hierarchy
* Interfaces: Iterable, Collection, List, Queue, Set, Map, Deque, SortedSet, SortedMap, ...
* Implementations: ArrayList, LinkedList, HashSet, HashMap, ...
* Algorithms: sort(), reverse(), max(), min(), ... -> in Collections class static methods

### Iterable interface
* To traverse any collection it provides an Iterator.
* Enable use of for-each loop.
* In java.lang package
* Methods
    * Iterator<T> iterator() // SAM
    * default Spliterator<T> spliterator()
    * default void forEach(Consumer<? super T> action)

### Collection interface
* Root interface in collection framework interface hierarchy.
* Most of collection classes are inherited from this interface (indirectly).
* Provides most basic/general functionality for any collection
* Abstract methods
    * boolean add(E e)
    * int size()
    * boolean isEmpty()
    * void clear()
    * boolean contains(Object o)
    * boolean remove(Object o)
    * boolean addAll(Collection<? extends E> c)
    * boolean containsAll(Collection<?> c)
    * boolean removeAll(Collection<?> c)
    * boolean retainAll(Collection<?> c)
    * Object[] toArray()
    * Iterator<T> iterator() -- inherited from Iterable<T>
* Default methods
    * default Stream<E> stream()
    * default Stream<E> parallelStream()
    * default boolean removeIf(Predicate<? super E> filter)

## Assignment
1. Write a generic static method to find minimum from an array of Number.
3. Use Arrays.sort() to sort array of Students using Comparator. The 1st level sorting should be on city (desc), 2nd level sorting should be on marks (desc), 3rd level sorting should be on name (asc).
    ```Java
    class Student {
        private int roll;
        private String name;
        private String city;
        private double marks;
        // ...        
    }
    ```
