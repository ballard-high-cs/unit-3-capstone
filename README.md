# AP Computer Science A — Unit 3 Capstone

## Your challenge
Design a small Java program around something personal to you or something you find humorous. Your program must contain two related classes and a tester class. Your topic and the meaning of your variables and constructors are your own decisions. Avoid generic AI-generated projects; be prepared to explain why you chose your design and how it works.

## Requirements
1. Create a primary class with a meaningful name and a second class representing an object that belongs to or is used by the primary class. Use separate Java files in `src/`, without package declarations.
2. The primary class must declare at least four non-static instance variables, including at least one each of `int`, `String`, `boolean`, and `double`.
3. Declare at least one additional instance variable whose type is your second class. Make all primary-class instance variables private and non-final so that getters and setters can access and update them.
4. Write exactly three public constructors in the primary class: an explicit no-argument constructor, a constructor accepting every instance variable (in the order listed in `project.properties`), and a distinct constructor with a meaningful application-specific purpose. Each constructor must result in a valid object.
5. Write public getters and setters for every instance variable, including the reference variable. For `favoriteFood`, use `getFavoriteFood()` and `setFavoriteFood(...)`; boolean getters may also use `isFavoriteFood()`. Getters return the field type; setters return `void` and accept one parameter of the field type. For this assignment, setters must store the supplied value directly.
6. Use `this` meaningfully in your constructors (for example, `this.name = name;` or constructor delegation with `this(...)`).
7. Declare a private static `int` class variable that counts how many primary-class objects have been created. Start at zero and increment exactly once for every successful construction, regardless of which constructor is used. Do not count secondary-class objects.
8. Create a tester class with a `public static void main(String[] args)` method. Demonstrate all three constructors, getters and setters (including the reference field), and the creation counter. You may provide a public static getter for the counter to display it.
9. Give the second class a meaningful implementation: at least one instance variable and a constructor. It must also provide a public no-argument constructor so the automated tests can create a reference object. 

## What to submit
- Three Java files inside `src/`: your primary class, second class and tester class.
- Completed `project.properties` (see the comments in that file).
- Completed `DESIGN.md`, in your own words.

Commit and push to the `main` branch of your GitHub repository. Open the **Actions** tab, select the latest **Unit 3 competency assessment** run, and read its summary. Revise and push again as needed. A failed check is feedback, not a final grade.

## Competencies
| ID | Competency | Evidence |
|---|---|---|
| U3-01 | Create compilable classes | Automated |
| U3-02 | Declare typed instance variables | Automated |
| U3-03 | Implement object composition | Automated |
| U3-04 | Apply encapsulation | Automated |
| U3-05 | Implement overloaded constructors | Automated + teacher review |
| U3-06 | Implement getters | Automated |
| U3-07 | Implement setters | Automated |
| U3-08 | Use `this` meaningfully | Teacher review (automated source hint) |
| U3-09 | Maintain a static creation counter | Automated |
| U3-10 | Create and use a tester | Automated entry point + teacher review |
| U3-11 | Explain a personal or humorous design | Teacher review |

Automated checks sample behavior; passing is not proof of correctness for every possible input. Teacher review confirms design intent, meaningful use of `this`, constructor defaults and purpose, and tester coverage. Do not modify the assessment files or workflow.
