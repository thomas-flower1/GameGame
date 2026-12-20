### Mobile Applications Design (CS4415 / CS6314)

### Game
### Student Information
Student Name: Thomas Flowers

Student ID: 123425562

Module: Mobile Applications Design (CS4415 / CS6314)

Programme: CS401

Submission Date:



### App Overview / App Purpose
A simple turn based game that tests the users knowledge on Kotlin made in Kotlin. The user must try and answer as many questions as they can correctly until they run out of health. Questions include finding errors in a variety of code segments, The intention of the game is to make something engaging that helps users get familiar with Compose and Kotlin,


### Intended Users

The intended users of this app are anyone who wants to gamify learning Kotlin and Jetpack Compose. This could be students learning it for college, software engineers coming from other languages, or anyone curious about mobile app development. The app is aimed at people who don't want to just read about
syntax but would rather read and interact with real code.


### Requirements


### Structure

### Data Mode;






### Main Features
*Describe some of the main features of the application*

#### Actions

#### Game State
The core of this whole app is communicating with the buttons and the game state. Basically, for each screen and state the buttons should behave differently and do different functions. The handling of this was to have a attribute in the game manager keep track of an GameState Enum. Each time a button is clicked it will compare against this attribute to dictate what action should happen. This could be something like moving the cursor to selete a different option, skip dialgoue or start the game.

#### The Quiz Class

#### Dialogue




### App Structure
*Describe the main screens/activities/fragments and how the user navigates between them.*

The app structure is based on a state machine which I think is best described with a diagram:

![diagram.png](diagram.png)


The app is composed of a single activity with many states. The user changes
state by selecting one of the on-screen options with the arrow buttons and
confirming with "A". This re-renders the screen and progresses the game state.
In certain states, "B" moves the user back to a previous state.

In summary, the user navigates the screens by using the arrow buttons to
select an option and the A button to confirm it and move to the next screen.


The coding architecture is fairly straightforward. The main activity
initialises a `GameManager`, which keeps track of global variables such as
screen size and the current game state. It also holds an `Entity` class which
tracks both the player and the enemy (health, status etc) and a `Quiz`
class, which tracks the questions and solutions.

The code is split across four files:

- **Main functions file:** contains the functions that run based on the game
  state. For example, the function that
  renders the title screen lives here.
- **Helper functions file:** contains helpers that support the main functions,
  such as reading a file or drawing a reusable UI element.
- **Interact file:** the core of the app. It tracks every button press and
  progresses the state based on which button was pressed. Mainly, this handles
  what the A button does to the game state, such as moving from the title
  screen to the tutorial screen.
- **Models file:** contains the class blueprints and enums used by the main
  activity. This is where the `Entity`, `GameManager` and `Quiz` classes are
  defined.


### Menus


### UI and design decisions
The UI is based of a retro gameboy emulator which is apparent from the layout of the controls, buttons and the screen size. It is inspired by all the different emulators available on the app store today that allow you to play old school games. 

This links into the theme of the UI elements looking like the original pokemon games. Altough their sprites had colour, all the other elements are desinged with that ui in mind. This was done in part because Kotlin is not meant for full on game development so I made sure to set the scope to be small and managble for Kotlin. This decison to use an old schoo UI meant that I coould focus more on the implementations. Overall, Im happy with how I managed to reactreat the UI using a variety of diffetn composables.

I have included some compariosn below to see for yourself:

TODO add screenshots from pokemon and my ui here




### Limitations and future improvements
*List any limitations honestly and explain what you would improve with more time.*

Limitation 1:

One of the main missing features that I feel this application had was the main quiz mechanic lacks any feedback. The purpose of this game is to get the user familiar with the basics of Kotlin and Jetpack compose and yet they have no way to tell where they make mistakes other than the game saying you got it right or wrong. Had I had some addiitonal time I would have added an additional game state that highlights the correct answer and a brief explanation to accompony it.

• Limitation 2:

Anothe area which I felt was lacking was that there was only one type of quiz that was available which was the one in which the user has to idenfity the bug in the given code example. I had plans for adding another type of question in which the use would have to select the correct missing piece of code from 4 different options. Unfortunaly, jus tgettign the whole game architectur, implementing and wirign quiz questions was too time consuming and creating another new system with additional quesiotns would have taken too long to complete. This feature would have balanced it out and made sure that the user was learning the syntax in a more practical way.



• Future improvement 1:

One of the features that I did not have time to fix and improve was how the file system was handled. For each question in the quiz a new file needed to be created which is uncessary and messy. Rather, an improvement would to have each question be a single line in a csv fila and have a helper function read and format the text that is then displayed to the sceen. This woould mean that we would only have to maintain a single file rather than many different files for the qustions. This would also speed up the app as currently there is some delay as each time the quiz runs it has to open a new file. Instead, with this approach we could preload all the data into the app allowing for a more repsonsive application.


• Future improvement 2:



