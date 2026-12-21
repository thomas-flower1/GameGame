## Student Information
- **Student Name:** Thomas Flowers
- **Student ID:** 123425562
- **Module:** Mobile Applications Design (CS4415 / CS6314)
- **Programme:** CS401
- **Submission Date:** 21/12/26
- **GitHub Link:** [Github](https://github.com/thomas-flower1/GameGame)

# \<Game\>
*Learning Kotlin in Kotlin*

## App Overview / App Purpose
A simple turn-based game that tests the user's knowledge of Kotlin, made in Kotlin. The user must try and answer as many questions as they can correctly until they run out of health. At the same time the user must try and defeat as many enemies as possible. Questions include finding errors in a variety of code segments. The intention of the game is to make something engaging that helps users get familiar with Compose and Kotlin.

The app consists of five main screens: **Title Screen**, **Tutorial Screen**, **Action Screen**, **Quiz Screen** and **Game Over Screen**. The UIs of which can be seen below.

| ![Title](title.png) | ![Tutorial](tutorial.png) | ![Action](action.png) |
| :-----------------: | :-----------------------: | :-------------------: |

| ![Question](question.png) | ![Game Over](game_over.png) |
| :-----------------------: | :-------------------------: |
## Intended Users
The intended users of this app are anyone who wants to gamify learning Kotlin and Jetpack Compose. This could be students learning it for college, software engineers coming from other languages or anyone curious about mobile app development. The app is aimed at people who don't want to just read about syntax but would rather read and interact with real code.

This means that there is a wide demographic who could find value in the app. The game aspect is intended to make users want to come back and beat their high score.

## Main Features Implemented
_Describe some of the main features of the application._
### Feature 1. Actions
The player can choose between three different actions: **Attack**, **Item** and **Run**.

**Attack** deals a fixed amount of damage to the duck and progresses the game state. **Item** on the other hand heals the player by a certain amount without exceeding the maximum health of 100. The number of times the player can heal is determined by the quantities displayed next to each healing item.

Finally, **Run** provides a way to quit the game. Selecting this option brings up a confirmation window before the player exits to the main screen.

| ![Attack](attack.png) | ![Item](item.png) | ![Run](run.png) |
|:-:|:-:|:-:|

### Feature 2. The Quiz Class
This class is responsible for parsing, loading and displaying the quiz questions on the screen. Upon initialisation a single Quiz object is created, which loads all the questions into memory. Each time the player enters the "Task" game state  a random question is selected and its corresponding solution line is also retrieved.

The `Quiz` object contains a method responsible for displaying the selected question on the screen and handling player input through the D-pad buttons, allowing the player to select an answer.

Depending on whether the selected answer is correct or incorrect, the next piece of dialogue is determined accordingly.

### Feature 3. Dialogue
Dialogue is another important part of the application. Enemy dialogue is randomly selected from a text file. The dialogue function randomly select a line from this file and render it on the screen inside the dialogue textbox.

To mimic other games in this genre, each letter is appended at a fixed time interval. This is implemented in Compose using a coroutine which appends the next character after a fixed delay. Each time the string is updated, Compose detects the state change and recomposes the relevant parts of the UI to display the updated text.

While the enemy dialogue is read from a file, the other dialogue sections use hardcoded values as their contents remain the same throughout the application. An example of this is the dialogue displayed when the player answers a question correctly or incorrectly. These dialogue options are hardcoded into the functions that handle them.

Both approaches use the same helper function to implement the typewriter effect and display the characters on screen avoiding duplicated code. A visual representation of this is available in the video demo.

### Feature 4. The Game Over Screen
The Game Over screen is relatively straightforward as it retrieves several variables from the `Entity` object. This object tracks the number of successful attacks and enemies defeated which are used to calculate the player's score. The scoring system awards 10 points for each enemy defeated and 1 point for each successful attack.

Once the player loses all their health, the game transitions from the main game loop into the Game Over state where the player's final score is displayed. The previous high score is also retrieved from persistent memory and displayed. If the player achieves a higher score during the current run, the stored high score is updated accordingly.

The completed Game Over screen, including the scoring information, can be seen below:

![High Score](high_score.png)

*The persistent data can be seen here as the high score is being fetched from the Room Database*
## App Structure
_Describe the main screens/activities/fragments and how the user navigates between them._

The app structure is based on a state machine, which I think is best described with a diagram:

![State Machine|700](state_machine.png)

The app is composed of a single activity with many states. The user changes state by selecting one of the on-screen options with the arrow buttons and confirming with "A". This recomposes the screen and progresses the game state.

The user can go back one state if they are in either the **Attack**, **Item** or **Run** Screen.

In summary, the user navigates the screens by using the arrow buttons to select an option and the A button to confirm it and move to the next screen.

The code is split across many files as seen below:

```text
com.example.project/
├── data/
│   └── Database.kt
├── helper/
│   └── Helper.kt
├── logic/
│   └── Interact.kt
├── models/
│   ├── Enums.kt
│   └── Models.kt
├── ui/
│   ├── theme/
│   ├── Components.kt
│   └── Screens.kt
└── MainActivity.kt
```

- **Database.kt**: Contains the Room setup for the high score.
- **Helper.kt**: Contains helper functions, primarily responsible for reading and processing CSV data.
- **Interact.kt**: Contains the button interaction logic. This includes moving the cursor up and down and selecting options using the "A" button.
- **Enums.kt**: Contains all enumerations used by the `Entity` and `GameManager` classes. These enums track player stats and the current game state.
- **Models.kt**:  Contains the Kotlin class definitions used throughout the project. The most notable classes are `GameManager`, `Quiz` and `Entity`. This file defines the classes and their associated methods.
- **Components.kt**: Contains reusable Jetpack Compose components used by elements within the main screens.
- **Screens.kt**: Contains the main functions called by `MainActivity`, depending on the current game state. It includes the composables responsible for rendering each of the main screens.

## Data Model / Data Handling
The `GameManager` stores all the important information for each round of the game. As a result, all the main functions take a reference to this object as a parameter and operate on the data stored within it. The `GameManager` is initialised at the start of the application and stores information such as the window dimensions, current game state, current context and more. Essentially, the `GameManager` is used to share important variables between the different screens of the application.

In addition to the `GameManager`, it was important to have some structure in how the questions and tutorial text were stored.  A different approach was used for each. Because of the way in which the tutorial text is setup, I found it easier to use a CSV to store the text for each screen. This solution wasn't the most efficient and would have benefit from the approach I settled on later for the `Quiz`. Each row of the CSV file corresponds with one of the three tutorial screens so it is just needs a means of keeping track of the index.

The quiz questions are stored in a single text file where each question separated by a `---` delimiter. Each section contains the question itself and a corresponding solution line which identifies the correct answer.

When the file is loaded by the `Quiz` class, it is split using the `---` delimiter. In simple terms, we read the file and store it as an array of question strings. The `Quiz` class then has a method that compares the index to the solution index, which determines whether the answer is correct or not.

```csv
@Composable  
fun example() {  
  Text(  
    modifier.padding(10.dp),  
    text = "Hello World",  
    fontSize = 10.sp  
    )  
}  
4  
---
```
*Example of a quiz entry with the solution*

Due to the nature of my app, there is not much need for persistent data. However, I used Room for one section of the application, tracking the high score. Once the game state is "Game Over" the corresponding function is called and does a query on the room database. It then fetches the past high score. If our current score is greater than the current high score, this new score is saved in the database.

## Technical implementation
### Kotlin Classes / Functions
There is a total of 4 different classes implemented in this file. The first one is the `GameManager`, which keeps track of the index of the cursor, window dimensions and the game state. This is passed into all the main Composable functions to tell them what the game state is and help with sizing screen elements.

The next class is the Entity class. This keeps track of both the player and the enemy health. This has a small secondary function in which it keeps track of what action the player has chosen. When in the "Action" state, it keeps track of the player's choice, storing either _attack_, _item_ or _run_. It contains helper functions for increasing and decreasing both the player and enemy health.

Another important class is the `Quiz` class, which loads all the questions, keeps track of the current one and compares the index with the solution index. It contains a helper Composable which displays the question on the screen and updates the cursor based on the D-pad button presses.

There is one small class called Item. This is a simple class I used to define the quantity and heal amount of all the items the player has.

The only functions of note in this project were the helper functions that were used to read from the text and CSV files. These assisted the Quiz class and the dialogue Composable.

### Navigation
Navigation is based on what you have selected with the D-pad and confirmed by pressing the A button. This makes navigation very intuitive and straightforward as it is as easy as selecting the option you want and confirming with the A button. It doesn't get any simpler than that.

To organise the UI elements, Column and Grid layouts were used extensively. Looking closer at the UI elements, you realise that they are everywhere. For example, the health bar has two rows, one for the name and one for the text. The action menu uses Grid and Column layouts to render the text within the grid and so on.
### Persistent Data and Architecture Choices
The data was discussed more extensively above. Text files and CSV files were used for the dialogue and the tutorial text, while Room was used for keeping track of the high score.

A repository was not used in the architecture of this app. This is mainly because it wasn't needed, as the app was not handling a lot of data. The one place where it could have fit in is in the GameManager for tracking the high scores but that would have been a lot of overhead just for a single value.

That does lead to one design decision though.  Why did I use Room instead of `SharedPreferences` for storing data? The reason, while not a good one, is that I didn't know `SharedPreferences` were a thing until after I had this feature implemented. In hindsight, it seems like overkill setting up this database for a single value when I could have used `SharedPreferences` instead.

## UI and Design Decisions
The layout of the UI is based on many different emulators available on the app store. These all mimic the design of the original Game Boy since those are the games they often emulate. Mine omits some of the extra buttons, but the main 4 direction controls, A and B buttons are there.

Since this game takes inspiration from the battle mechanics of the old Pokémon games, mainly Pokémon Red and Blue, it is just a black and white UI. That style is present throughout the UI with the double borders, the pixel text and the health bars. It differs only by the fact that the original games had coloured pixel art sprites, which this does not.

In terms of usability, I think having a very basic set of buttons makes it simple and accessible for any user. The buttons are large and spaced apart, preventing accidental misclicks too. The high contrast between the buttons and the "case" colour makes the buttons stand out. Pressing the buttons gives quick and intuitive feedback. It is a familiar layout to anyone who has played on a Game Boy device before. In addition, the buttons do a consistent action throughout. A to progress and the arrow buttons to move the cursor.

As well as the high contrast, the images contain descriptions so that any screen readers can pick them up and describe what's on the screen verbally.

Example of the UI can be seen below:

| ![Title](title_mobile.png) | ![Question](question_mobile.png) | ![Action](action_mobile.png) |
|:-:|:-:|:-:|

## Testing
The testing for this app was nothing complicated. I would set the game manager to whatever state I was working on currently and make sure that everything was working as intended. That means testing all the buttons per state and making sure that I could navigate smoothly from one screen to the next.

While testing these game states, I would check that all the UI components were in the correct location and that the correct components were showing up. I didn't use the preview option much since recompiling after making a few tweaks was fast.

A lot of the testing involved playtesting, doing many end-to-end playthroughs of the game and making sure that things like health, score and items all behaved as expected.

- **Android Studio version:** Android Studio Quail 4 | 2026.1.4 Patch 1
- **Gradle version:** 9.6.0
- **Target AVD/device:** Pixel 10a
- **API level:**  37 (targetSdk and compileSdk)
- **Tests performed:** Tested all buttons per game state, Tested navigation, Tested health and scoring mechanics, Tested cursor indexes
- **Known issues found:** No issues have been found.

## Limitations and Future Improvements
*List any limitations honestly and explain what you would improve with more time*

In this section I will describe some limitations (things that could have been added )and Future Improvements (things in the code I wish I had done better)

### Limitation 1
One of the main missing features that I feel this application had was feedback for the main quiz mechanic. The purpose of this game is to familiarise users with the basics of Kotlin and Jetpack Compose, yet they have no way of knowing where they made mistakes other than the game telling them whether their answer was right or wrong. Had I had some additional time, I would have added an additional game state that highlights the correct answer and provides a brief explanation.

### Limitation 2
Another area which I felt was lacking was that there was only one type of quiz available, which was the one in which the user has to identify the bug in the given code example. I had plans for adding another type of question in which the user would have to select the correct missing piece of code from four different options. Unfortunately, just getting the whole game architecture implemented and writing quiz questions was too time-consuming and creating another new system with additional questions would have taken too long to complete.

This feature would have balanced it out and made sure that the user was learning the syntax in a more practical way.

### Future Improvement 1
I think the overall button system was very messy and would be worthy of an overhaul. I think it would be better if this system were similar to how the `GameActivity` handles state. The button press would check the current state and call a function that executes code based on it, rather than relying on a long list of messy if statements. The solution I currently have in place is barely usable for this game and would not scale well for larger applications.
### Future Improvement 2
Another improvement that could have been added was a reusable Composable that draws the bordered box and takes the size parameters. This box is used for the dialogue and the quiz screens. There is duplicate code for these two implementations due to the sizing. I would clean this section up to make one reusable Composable that would take size as a parameter and would call this from both the dialogue and the quiz draw functions.

The bordered box does exist, but it has hardcoded dimensions. The change would include expanding the parameters for this component and calling it in the quiz draw function.

### References and resources used

The tutorials used were for learning Kotlin basics and setting up Room:
- **Kotlin Basics:** [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- **Kotlin Grids:** [Jetpack Compose Grids](https://developer.android.com/develop/ui/compose/lists#lazy-grids)
- **Room Tutorial:** [YouTube Tutorial](https://www.youtube.com/watch?v=IHs0yPa2Nv4)
- **Reading files in Android Studio:** [How to Read a File in Android](https://www.geeksforgeeks.org/kotlin/how-to-read-a-file-in-android/)

For the ASCII art generation:
- **Text:** [ASCII Text Generator](https://patorjk.com/software/taag/#p=display&f=Bleach&t=Hello&x=none&v=4&h=4&w=80&we=false&ft=thedraw)
- **Creating the duck sprite:** [ASCII Draw Studio](https://www.asciiart.eu/ascii-draw-studio/app)

*AI was used for learning Kotlin syntax but all the code and implementations are my own*
## Screen Structure Table
*Changed the example table to better fit my game*

| Screen | Purpose | Main layout/file |
|---|---|---|
| Title Screen | Introduces the game and allows the player to start. | `Screens.kt` |
| Tutorial Screen | Explains the game mechanics and how to play. | `Screens.kt` |
| Action Screen | Allows the player to choose between attacking, using an item or running. | `Screens.kt` |
| Quiz Screen | Displays quiz questions and allows the player to select an answer. | `Screens.kt`, `Quiz` |
| Game Over Screen | Displays the end of the game when the player loses. | `Screens.kt` |
