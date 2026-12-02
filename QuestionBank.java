import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Stores the full pool of OOP 101 quiz questions (Lessons 3-7) and hands out
 * random questions without repeating any question until its pool is exhausted.
 */
public class QuestionBank {

    private final List<Question> easyPool = new ArrayList<>();
    private final List<Question> hardPool = new ArrayList<>();

    private final List<Question> usedEasy = new ArrayList<>();
    private final List<Question> usedHard = new ArrayList<>();

    private final Random random = new Random();

    public QuestionBank() {
        fillEasyPool();
        fillHardPool();
    }

    /**
     * Returns a random question of the given difficulty that has not been
     * used yet in this run. If the whole pool was asked, it starts over.
     */
    public Question getRandomQuestion(Question.Difficulty difficulty) {
        List<Question> pool = easyPool;
        List<Question> used = usedEasy;
        if (difficulty == Question.Difficulty.HARD) {
            pool = hardPool;
            used = usedHard;
        }

        if (used.size() >= pool.size()) {
            used.clear(); // every question was asked once: refill the pool
        }

        Question question;
        do {
            question = pool.get(random.nextInt(pool.size()));
        } while (used.contains(question));

        used.add(question);
        return question;
    }

    // ------------------------------------------------------------------
    // Helper factories: one readable line per question.
    // ------------------------------------------------------------------

    private static Question easy(String text, String a, String b, String c, String d, int answerIndex) {
        return new Question(text, new String[]{a, b, c, d}, answerIndex, Question.Difficulty.EASY);
    }

    private static Question hard(String text, String a, String b, String c, String d, int answerIndex) {
        return new Question(text, new String[]{a, b, c, d}, answerIndex, Question.Difficulty.HARD);
    }

    // ------------------------------------------------------------------
    // EASY pool: OOP 101 Lessons 3-7 fundamentals (55 questions)
    // ------------------------------------------------------------------

    private void fillEasyPool() {
        // Lesson 3: Java Functions and Arrays (15)
        easyPool.add(easy("Which benefit of Java functions breaks big tasks into smaller manageable methods?", "Modularity", "Overloading", "Upcasting", "Garbage Collection", 0));
        easyPool.add(easy("In a Java method header, what specifies the visibility and accessibility of the method?", "Return Type", "Access Modifier", "Parameter List", "Method Body", 1));
        easyPool.add(easy("Which aspect of a function introduces its name, parameters, and return type?", "Function Call", "Function Body", "Function Declaration", "Function Loop", 2));
        easyPool.add(easy("What do we call the placeholder variables declared in a method header?", "Actual parameters", "Return values", "Global fields", "Formal parameters", 3));
        easyPool.add(easy("What is another term for the actual parameters passed when calling a method?", "Arguments", "Modifiers", "Attributes", "Indices", 0));
        easyPool.add(easy("Which keyword exits a method and sends a value back to the caller?", "break", "return", "void", "throw", 1));
        easyPool.add(easy("Which return type is used when a Java method does not return any value?", "null", "empty", "void", "none", 2));
        easyPool.add(easy("In a recursive function, what part tells the function when to stop calling itself?", "Recursive Case", "Method Header", "Loop Counter", "Base Case", 3));
        easyPool.add(easy("Which array declaration style is preferred in Java?", "type[] arrayName;", "arrayName[] type;", "array type arrayName;", "type arrayName();", 0));
        easyPool.add(easy("What is the index of the FIRST element in a Java array?", "1", "0", "-1", "arr.length", 1));
        easyPool.add(easy("For int[] arr = new int[5]; what does arr.length return?", "4", "6", "5", "0", 2));
        easyPool.add(easy("Which component automatically cleans up unused objects in Java?", "Compiler", "Scanner", "Pre-processor", "Java Virtual Machine (JVM)", 3));
        easyPool.add(easy("Which loop introduced in Java 5 cleanly iterates over arrays and Iterable collections?", "foreach loop", "do-while loop", "switch loop", "goto loop", 0));
        easyPool.add(easy("In a 2D array values[0][1], what do 0 and 1 represent?", "column then row", "row then column", "start then end", "size then value", 1));
        easyPool.add(easy("Which built-in method copies a block of elements from one array to another?", "Arrays.paste()", "Array.move()", "System.arraycopy()", "String.copy()", 2));

        // Lesson 4: Exception Handling (12)
        easyPool.add(easy("What is an exception in Java?", "A syntax comment", "A type of loop", "A class blueprint", "An unexpected event during execution that interrupts normal flow", 3));
        easyPool.add(easy("Which exception is thrown when dividing an integer by zero (10 / 0)?", "ArithmeticException", "NullPointerException", "NumberFormatException", "InputMismatchException", 0));
        easyPool.add(easy("Which exception occurs when accessing numbers[10] on an array of size 5?", "NumberFormatException", "ArrayIndexOutOfBoundsException", "ArithmeticException", "NullPointerException", 1));
        easyPool.add(easy("Which exception occurs when calling a method on a null reference?", "InputMismatchException", "ArithmeticException", "NullPointerException", "ArrayIndexOutOfBoundsException", 2));
        easyPool.add(easy("Which exception is thrown by Integer.parseInt(\"abc\")?", "ArithmeticException", "NullPointerException", "InputMismatchException", "NumberFormatException", 3));
        easyPool.add(easy("Which exception occurs when the user enters text where Scanner expects an int?", "InputMismatchException", "NumberFormatException", "ArithmeticException", "NullPointerException", 0));
        easyPool.add(easy("Which block wraps risky code that might cause a runtime error?", "catch", "try", "finally", "throws", 1));
        easyPool.add(easy("Which block handles an exception after it occurs in a try block?", "try", "finally", "catch", "throw", 2));
        easyPool.add(easy("Which block always executes after try/catch to release resources like Scanner?", "catch", "throws", "try", "finally", 3));
        easyPool.add(easy("Which keyword is used inside a method to manually throw one exception?", "throw", "throws", "catch", "raise", 0));
        easyPool.add(easy("Which symbol separates multiple exception types in a Java multi-catch block?", "&", "|", "||", ",", 1));
        easyPool.add(easy("Which method on an exception object e retrieves its error message?", "e.readError()", "e.toText()", "e.getMessage()", "e.printText()", 2));

        // Lesson 5: OOP - Encapsulation (11)
        easyPool.add(easy("In Java OOP, what is the relationship between a class and an object?", "An object is a blueprint; a class is an instance", "They are identical terms", "A class is only for enums", "A class is a blueprint; an object is an actual instance", 3));
        easyPool.add(easy("Which OOP principle keeps data and methods in one class and controls access?", "Encapsulation", "Inheritance", "Recursion", "Iteration", 0));
        easyPool.add(easy("In a class, what do fields/properties represent?", "The loops in the class", "The state or characteristics of an object", "The compiler flags", "The exception handlers", 1));
        easyPool.add(easy("Which access modifier makes a member accessible ONLY within its own class?", "public", "protected", "private", "package-private", 2));
        easyPool.add(easy("What is the special method that has the same name as the class and initializes objects?", "Destructor", "Accessor", "Mutator", "Constructor", 3));
        easyPool.add(easy("What does Java automatically provide if a class defines no constructor at all?", "A default constructor with no parameters", "A parameterized constructor", "A private getter", "A compile error", 0));
        easyPool.add(easy("What are public methods that return private field values without modifying them called?", "Setters (Mutators)", "Getters (Accessors)", "Constructors", "Interfaces", 1));
        easyPool.add(easy("What is the standard Java naming convention for a setter method?", "getVariableName()", "changeVariableName()", "setVariableName(newValue)", "putVariableName(newValue)", 2));
        easyPool.add(easy("Which special Java data type restricts a variable to a fixed set of choices?", "array", "void", "package", "enum", 3));
        easyPool.add(easy("How should enum constant values be written according to Java convention?", "UPPERCASE", "lowercase", "camelCase", "with spaces", 0));
        easyPool.add(easy("According to Java's public type rule, a top-level public class or enum must...", "be inside Main.java", "match its .java file name", "have no constructors", "be declared static", 1));

        // Lesson 6: OOP - Inheritance (8)
        easyPool.add(easy("Which OOP principle lets a class reuse properties and behaviors of another class?", "Encapsulation", "Abstraction", "Inheritance", "Recursion", 2));
        easyPool.add(easy("Which keyword is used in Java to declare that a subclass inherits from a superclass?", "implements", "inherits", "super", "extends", 3));
        easyPool.add(easy("What kind of relationship does inheritance represent between subclass and superclass?", "is-a", "has-a", "uses-a", "copies-a", 0));
        easyPool.add(easy("Which keyword calls the constructor of the parent class from a subclass?", "this()", "super()", "parent()", "base()", 1));
        easyPool.add(easy("When a subclass inherits directly from a single parent class, it is called...", "Multi-level inheritance", "Interface segregation", "Single inheritance", "Constructor chaining", 2));
        easyPool.add(easy("What is the class that provides inherited members to child classes called?", "Subclass", "Interface", "Enum", "Superclass (Parent Class)", 3));
        easyPool.add(easy("Which annotation tells the compiler a subclass method intends to override a parent method?", "@Override", "@Super", "@Extends", "@Overload", 0));
        easyPool.add(easy("Which access modifier is known as the 'family secret' because subclasses can access it?", "private", "protected", "default", "static", 1));

        // Lesson 7: OOP - Polymorphism & Abstraction (9)
        easyPool.add(easy("Which OOP principle allows one method or interface to behave in different ways?", "Encapsulation", "Abstraction", "Polymorphism", "Iteration", 2));
        easyPool.add(easy("Which OOP principle hides complex details and exposes only essential features?", "Inheritance", "Recursion", "Overloading", "Abstraction", 3));
        easyPool.add(easy("Can an abstract class be instantiated directly using the new keyword?", "No, it cannot be instantiated directly", "Yes, always", "Only if it has a main method", "Only in the same package", 0));
        easyPool.add(easy("What does an abstract method NOT have in its declaration?", "A return type", "A method body", "A method name", "An access modifier", 1));
        easyPool.add(easy("Which keyword does a class use to follow an interface contract?", "extends", "uses", "implements", "inherits", 2));
        easyPool.add(easy("What naming convention do Java interfaces follow?", "snake_case", "ALL_CAPS", "lowercase", "PascalCase (UpperCamelCase)", 3));
        easyPool.add(easy("Which of these follows Java's recommended interface naming convention?", "Bookable", "I_Redeemable", "drawable", "Printable1", 0));
        easyPool.add(easy("In HotelRoom room1 = new StandardRoom(101); what is HotelRoom?", "The object creation", "The reference type", "The reference variable", "The constructor", 1));
        easyPool.add(easy("Which two mechanisms are commonly used to achieve polymorphism in Java?", "Arrays and loops", "try and catch", "Method overriding and interfaces", "Getters and setters", 2));
    }

    // ------------------------------------------------------------------
    // HARD pool: Deep OOP 101 Lessons 3-7 mastery (40 questions) - bosses
    // ------------------------------------------------------------------

    private void fillHardPool() {
<<<<<<< HEAD
        // Lesson 3: Pass-by-Value, Recursion, Arrays & Functions (9)
        hardPool.add(hard("In PassByValue, int num = 98 is passed to changeValue(num) which sets num = 100. What prints in main?", "100", "98", "0", "Compile error", 1));
        hardPool.add(hard("Why does changing a primitive parameter inside a Java method not alter the caller's variable?", "Java passes a copy of the argument (pass-by-value)", "Java primitives are immutable constants", "Methods cannot modify int variables", "The JVM resets local variables", 0));
        hardPool.add(hard("In FibonacciRecursive (base n <= 1 returns n; else f(n-1) + f(n-2)), what does fibonacci(6) return?", "5", "6", "8", "13", 2));
        hardPool.add(hard("When is recursion preferred over iteration according to Lesson 3?", "Counting from 1 to 100", "Traversing a simple 1D array", "Maximizing memory efficiency", "Problems naturally broken into smaller subproblems like trees or backtracking", 3));
        hardPool.add(hard("In System.arraycopy(source, 6, destination, 0, 2), what does the 6 represent?", "Starting 0-based index in the source array", "Number of elements to copy", "Starting index in destination", "Total length of source", 0));
        hardPool.add(hard("Why is System.arraycopy() faster than copying elements one by one in a for loop?", "It skips array bounds checking", "It copies a whole block of data at the hardware level", "It uses recursion internally", "It converts arrays into Strings", 1));
        hardPool.add(hard("In a 2D array traversal, what do arr.length and arr[i].length represent respectively?", "Columns and rows", "Total elements and row index", "Number of rows and number of columns in row i", "First and last elements", 2));
        hardPool.add(hard("What is required for a collection to work with Java's foreach loop?", "It must extend Object only", "It must be a 2D array", "It must be declared static", "It must be an array or implement Iterable, with matching data type", 3));
        hardPool.add(hard("What is the difference between dynamic and compile-time memory allocation in Java?", "Dynamic uses the new operator at runtime; compile-time is static allocation", "Compile-time uses the new operator", "Dynamic allocation never uses garbage collection", "Arrays cannot be dynamically allocated", 0));

        // Lesson 4: Exception Handling Mechanics (9)
        hardPool.add(hard("In what order must multiple catch blocks be arranged in Java?", "Most general to most specific", "Most specific to most general", "Alphabetical order", "Any order works", 1));
        hardPool.add(hard("What happens if catch (Exception e) is placed BEFORE catch (ArithmeticException e)?", "Both catch blocks execute", "ArithmeticException still runs first", "The specific ArithmeticException block is never reached (compile error)", "The finally block is skipped", 2));
        hardPool.add(hard("What is the key difference between throw and throws?", "throw declares multiple exceptions; throws executes one", "They are interchangeable keywords", "throws is used inside a method body", "throw manually throws one exception inside a method; throws declares possible exceptions in a method header", 3));
        hardPool.add(hard("How do you pass a custom error message to the parent Exception class in a custom exception?", "Call super(message) inside the custom exception constructor", "Assign message = e.error", "Use throws message", "Override main()", 0));
        hardPool.add(hard("When should you use Java's multi-catch syntax: catch (ArithmeticException | NumberFormatException e)?", "When you want to ignore all errors", "When different exception types require the exact same handling", "When catching parent and child exceptions together", "When replacing try blocks", 1));
        hardPool.add(hard("Why does Lesson 4 warn NOT to use catch (Exception e) everywhere?", "It causes syntax errors in Java 8+", "It slows down loops", "Specific catches are more precise and better for targeted recovery", "Exception cannot catch runtime errors", 2));
        hardPool.add(hard("In BankAccountHandling, if a user types \"a\" for input.nextDouble() with catch (Exception e), why does e.getMessage() print null?", "Because nextDouble() returns null", "Because finally cleared the message", "Because InsufficientBalanceException was thrown", "Because InputMismatchException has no default detail message", 3));
        hardPool.add(hard("Which statement correctly declares a custom checked exception class in Java?", "class InsufficientBalanceException extends Exception", "class InsufficientBalanceException implements Try", "enum InsufficientBalanceException extends Error", "interface InsufficientBalanceException throws Exception", 0));
        hardPool.add(hard("What is the primary engineering purpose of a finally block?", "To catch unhandled exceptions", "To execute cleanup code like closing files, DB connections, or Scanner", "To retry the try block automatically", "To declare checked exceptions", 1));

        // Lesson 5: Encapsulation, Constructors & Multi-File Architecture (8)
        hardPool.add(hard("What is the difference between method overloading and method overriding?", "Overloading changes return type only; overriding changes class name", "They are the same concept", "Overloading has the same name with different parameter lists; overriding redefines an inherited method with the same name and parameters", "Overriding happens within the same class only", 2));
        hardPool.add(hard("How does Java determine which overloaded constructor to invoke?", "It always calls the first constructor in the file", "It picks the constructor with the most parameters", "It asks the user at runtime", "Based on the number and types of arguments supplied when creating the object", 3));
        hardPool.add(hard("What is constructor chaining in Java?", "Using this() to call another constructor in the same class to reuse initialization logic", "Calling new inside a loop", "Putting two public classes in one file", "Calling a getter from a setter", 0));
        hardPool.add(hard("Why shouldn't every private instance variable automatically have a setter?", "Java limits classes to 3 setters", "Some values (like room number or order ID) should stay fixed or change only via controlled methods", "Setters break compilation with enums", "Private fields cannot be modified by setters", 1));
        hardPool.add(hard("Why is enum RoomType better than String roomType in HotelRoom?", "Enums use less disk space when compiled", "Strings cannot be compared in Java", "Enums restrict values to declared constants and reject invalid typos like \"Delux\"", "Enums automatically generate getters", 2));
        hardPool.add(hard("What visibility does a class member with NO access modifier (package-private) have?", "Accessible from any class anywhere", "Accessible only inside its own class", "Accessible to subclasses in other packages", "Accessible within its own class and other classes in the same package", 3));
        hardPool.add(hard("Why can't you put both public class Main and public class HotelRoom inside Main.java?", "Java's public type rule requires each top-level public class or enum to be in a file with the same name", "Java only allows one class per folder", "Main.java cannot reference other classes", "HotelRoom must be an enum", 0));
        hardPool.add(hard("When separate .java files are in the same folder and package, how do they access each other?", "By copying code into one file", "They can refer to one another directly without additional imports", "By declaring every field static", "Only through System.arraycopy()", 1));

        // Lesson 6: Inheritance & Access Modifiers (6)
        hardPool.add(hard("In StandardRoom extends HotelRoom, why does accessing HotelRoom's private roomType directly cause a compile error?", "Private fields are deleted during inheritance", "Subclasses cannot have fields", "Inherited does not mean directly accessible; private members belong to the parent's implementation", "Enums cannot be inherited", 2));
        hardPool.add(hard("How can a subclass work with a private field declared in its parent class?", "By redeclaring the parent class", "By using the extends keyword twice", "By changing the file name", "Through accessible methods (like getters/methods) provided by the parent, or making it protected", 3));
        hardPool.add(hard("Where is a protected member accessible in Java?", "Within the same class, same package, and subclasses even across different packages", "Only within the exact same class", "Only inside subclasses in the same file", "Everywhere without restriction", 0));
        hardPool.add(hard("In HotelRoom -> DeluxeRoom -> PremiumDeluxeRoom, what type of inheritance is demonstrated?", "Single inheritance", "Multi-level inheritance", "Multiple class inheritance", "Interface inheritance", 1));
        hardPool.add(hard("What is the main benefit of placing shared fields and checkIn()/checkOut() in parent class HotelRoom?", "It makes all fields public", "It forces every subclass to rewrite checkIn()", "It promotes code reusability and eliminates code duplication across subclasses", "It removes the need for constructors", 2));
        hardPool.add(hard("In StandardRoom(int roomNumber), what does super(roomNumber, RoomType.STANDARD, 1500.00) do?", "Creates a second unrelated object", "Calls StandardRoom's own constructor recursively", "Overrides HotelRoom's displayDetails()", "Invokes the parent HotelRoom constructor to initialize inherited fields", 3));

        // Lesson 7: Polymorphism, SOLID, Abstract Classes & Interfaces (8)
        hardPool.add(hard("In HotelRoom room1 = new StandardRoom(101); what is assigning a subclass object to a superclass reference called?", "Implicit upcasting", "Downcasting", "Constructor chaining", "Method overloading", 0));
        hardPool.add(hard("For HotelRoom room1 = new StandardRoom(101); which version of an overridden method runs when called on room1?", "Always HotelRoom's version", "StandardRoom's version, determined at runtime (runtime polymorphism)", "Whichever was compiled first", "Neither; it throws NullPointerException", 1));
        hardPool.add(hard("Which SOLID principle states we can use StandardRoom, DeluxeRoom, and SuiteRoom wherever a HotelRoom is expected?", "Single Responsibility Principle", "Open/Closed Principle", "Liskov Substitution Principle", "Dependency Inversion Principle", 2));
        hardPool.add(hard("Which SOLID principle allows introducing a new FamilyRoom subclass without modifying existing room subclasses?", "Interface Segregation Principle", "Liskov Substitution Principle", "Dependency Inversion Principle", "Open/Closed Principle", 3));
        hardPool.add(hard("If abstract class HotelRoom implements Bookable and implements bookRoom() and cancelBooking(), what must StandardRoom do?", "StandardRoom inherits those implementations and does not need to re-implement Bookable", "StandardRoom must redeclare implements Bookable", "StandardRoom cannot extend HotelRoom", "StandardRoom must be declared abstract", 0));
        hardPool.add(hard("Why does ConferenceHall implement Bookable instead of extending HotelRoom?", "Java forbids extending HotelRoom more than three times", "A conference hall is bookable, but it is not a type of hotel room (unrelated inheritance family)", "Interfaces can hold constructors while classes cannot", "ConferenceHall cannot have private fields", 1));
        hardPool.add(hard("Which statement accurately compares an abstract class and an interface in Java?", "Neither can have abstract methods", "An interface can have constructors, an abstract class cannot", "An abstract class can have constructors and instance fields; a class can extend one class but implement multiple interfaces", "A class can extend multiple abstract classes", 2));
        hardPool.add(hard("What happens if an abstract class implements an interface without implementing all of its methods?", "It immediately fails to compile", "The interface methods are deleted", "The JVM generates empty bodies at runtime", "It is allowed, but any concrete subclass must fulfill the remaining interface methods", 3));
=======
        hardPool.add(hard("What is encapsulation?", "Making all fields public", "Hiding data and exposing it through methods", "Copying one object into another", "Writing code faster", 1));
        hardPool.add(hard("Which statement about an abstract class is TRUE?", "It can be instantiated directly", "It cannot have constructors", "It can hold both abstract and normal methods", "It cannot have fields", 2));
        hardPool.add(hard("Method overloading is resolved at...", "runtime", "compile time", "garbage collection time", "program shutdown", 1));
        hardPool.add(hard("Overriding a method requires the subclass method to have...", "a different name", "the same signature", "the static keyword", "a different return type", 1));
        hardPool.add(hard("Which keyword calls the parent class constructor?", "parent()", "base()", "super()", "this()", 2));
        hardPool.add(hard("Which keyword prevents a class from being subclassed?", "sealed", "final", "locked", "private", 1));
        hardPool.add(hard("A superclass reference pointing to a subclass object demonstrates...", "encapsulation", "polymorphism", "abstraction", "serialization", 1));
        hardPool.add(hard("Which collection does NOT allow duplicate elements?", "ArrayList", "LinkedList", "HashSet", "Vector", 2));
        hardPool.add(hard("A member with no access modifier is visible to...", "everyone", "only its own class", "the same package", "no one", 2));
        hardPool.add(hard("What does the instanceof operator check?", "the memory size of an object", "whether an object is of a given type", "how many references point to an object", "whether a thread is running", 1));
        hardPool.add(hard("Which exception type must be caught or declared with throws?", "RuntimeException", "NullPointerException", "A checked exception", "StackOverflowError", 2));
        hardPool.add(hard("When does a finally block run?", "only when the try block succeeds", "only when an exception is thrown", "always, after try/catch (unless the JVM exits)", "never", 2));
        hardPool.add(hard("Before Java 8, an interface method is by default...", "private and final", "public and abstract", "protected and static", "package-private", 1));
        hardPool.add(hard("What does the static keyword mean on a method?", "the method runs faster", "the method belongs to the class, not to any object", "the method cannot be called twice", "the method must be private", 1));
        hardPool.add(hard("What is an anonymous class?", "a class with no package", "a class declared and instantiated at once, with no name", "a class that was deleted", "a class with no methods", 1));
        hardPool.add(hard("Which interface lets objects be sorted in their natural order?", "Runnable", "Comparator", "Comparable", "Serializable", 2));
        hardPool.add(hard("What is the difference between String and StringBuilder?", "there is no difference", "StringBuilder can be changed after creation, String cannot", "String can be changed, StringBuilder cannot", "StringBuilder is always slower", 1));
        hardPool.add(hard("If a subclass overrides a method, which version runs?", "always the superclass version", "the version of the actual object at runtime", "a random one", "both, one after the other", 1));
        hardPool.add(hard("What does this(...) do inside a constructor?", "calls another constructor of the same class", "creates a new object", "calls the parent constructor", "exits the constructor", 0));
        hardPool.add(hard("Which statement about constructors is TRUE?", "constructors declare a return type", "a class can only have one constructor", "constructors share the class name and have no return type", "constructors are always static", 2));
        hardPool.add(hard("What does the final keyword do on a method?", "It prevents the method from being overridden", "It makes the method static", "It makes the method abstract", "It prevents the method from being called", 0));
        hardPool.add(hard("Which collection stores key-value pairs?", "HashSet", "ArrayList", "HashMap", "Stack", 2));
        hardPool.add(hard("Can an interface be instantiated directly with new?", "Yes, always", "No, only a class implementing it can be", "Yes, if it has no methods", "Only inside the same package", 1));
        hardPool.add(hard("What is the difference between == and equals() for Strings?", "== compares references, equals() compares content", "== compares content, equals() compares references", "There is no difference", "== is faster, so it is always correct", 0));
        hardPool.add(hard("What happens if a concrete class does not implement all abstract methods it inherits?", "It compiles normally", "The missing methods are generated automatically", "It runs with a warning", "It must be declared abstract", 3));
        hardPool.add(hard("Which statement about interfaces and multiple inheritance is TRUE?", "A class can extend multiple classes", "Interfaces cannot be implemented", "A class can implement multiple interfaces", "Only abstract classes can have multiple parents", 2));
        hardPool.add(hard("What does the protected access modifier allow?", "Access only within the same class", "Access from the same package and from subclasses", "Access from everywhere", "Access only from other packages", 1));
        hardPool.add(hard("What is the purpose of the toString() method?", "To return a String representation of the object", "To convert a String into an object", "To compare two Strings", "To delete the object", 0));
        hardPool.add(hard("What is autoboxing?", "Putting objects inside arrays", "Converting a class into an interface", "Copying an object into a new box", "Automatic conversion between a primitive and its wrapper class", 3));
        hardPool.add(hard("What does the throws keyword do in a method declaration?", "It throws an exception immediately", "It catches an exception", "It declares that the method may pass an exception to its caller", "It stops the program", 2));
        hardPool.add(hard("Which OOP concept allows one interface to be used for different implementations?", "Encapsulation", "Polymorphism", "Inheritance", "Constructor", 1));
        hardPool.add(hard("What is the main purpose of an interface in Java?", "To store objects directly", "To create primitive variables", "To define methods that implementing classes must provide", "To prevent all inheritance", 2));
        hardPool.add(hard("Which keyword prevents a method from being overridden by a subclass?", "static", "private", "final", "protected", 2));
        hardPool.add(hard("What will happen if a class implements an interface but does not implement all of its abstract methods?", "The class must be declared abstract", "The interface is automatically deleted", "The methods become private", "The program ignores the missing methods", 0));
        hardPool.add(hard("Which statement correctly describes constructor overloading?", "A class has constructors with different parameter lists", "A constructor is inherited from another class", "A constructor is declared with a return type", "A constructor can only be called once", 0));
>>>>>>> 656b7e139e8886231d35475a63b7840c3c9c6bd2
    }
}
