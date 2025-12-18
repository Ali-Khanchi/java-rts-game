# Report

Authors listed alphabetically:\
Ali Al-Khanchi (s5181550) & Max von Klemperer (s5060567)

## Introduction

This program simulates a real-time strategy (rts) involving two teams, a good force and an evil force.
The forces aim to eliminate one another, and each has their own armies with different units. A map is
created using locations and roads. Locations and roads have events which cause unexpected circumstances
to any army that encounters it. The player is given the option of setting up the map, adding
armies and units, and adding events to locations and roads. The player can then simulate a battle
between the forces, the armies battle when facing an opposing force while at the same time encountering
events. Finally, the player can export the current state of the program to JSON to get a human-readable
text depicting the state.

## Program design

The program is structured using the MVC pattern. We started with adding the map, which is our model.
We store in here names, connections, and many other quantifiable variables. The model later was expanded
to include armies, units, and simulations. We chose for the graph (our map) to store everything, starting
with nodes and edges, which store armies and events. We avoid having our model classes store a reference
to their parent to avoid coupling issues. We also avoided using static classes and methods to avoid such
tight coupling. Furthermore, within the model classes we take care to avoid importing classes from view
or controller (except for observer interfaces) to not break the pattern.

The view package includes the classes responsible for displaying something to the player, they do not
contain any actual information about the model, they read from the model but never update it.
Since the model and view are made independent of each other we can easily replace the view with an
alternative without requiring a lot of refactoring.

Withing the controller package, we have various action listeners for our buttons as well as interfaces
for different observers. These classes are the link between a player interaction with the view and the
model. Using the observer pattern we notify all views of a change within the model.

## Evaluation of the program

We were able to follow the MVC pattern very effectively, implementing mouse clicking
and dragging interactions works smoothly. We made sure to thoroughly test our program
with various edge cases and checked the JSON's validity in an online validator. We managed to implement
all the features required, however we did have some bonus features we wanted to implement that didn't
make the cut. Loading from JSON is an example, this would make an undo button easy to implement
by storing the JSON for every previous state and loading it when the player prompts an undo.

We aimed to use enums when it made most sense, such as for factions and units which had fixed names.
Enums were also used for JSON types (NUMBER, STRING, ARRAY, OBJECT...), this made working with JSON
saving easy to read for us as developers and avoid us using magic numbers. 

A nice extensible feature is that we made it so that we are not limited to 2 teams within the game.
We aimed to make it possible to add more teams and expect the program to work.

Some small things we made sure to implement helped to improve the design of our program
We tried to create pure functions where it was possible since they are reliable and good design. We
avoided using magic numbers by implementing enums. We avoid using redundant fields and also don't compare by
reference. Within the controller classes, for JButton actions, we avoided using lambda functions and opted for making classes
for each action.
We struggled a bit with code coupling in the last assignment, so we worked on preventing that
by ensuring good design. Finally, we made sure that classes are responsible for one thing and one thing
only.

Something that we could have done differently is the player interaction, generating a random map for
the player and random enemies to fight. This would make for a more interactable game with a goal to beat.
Another thing is allowing the player to add teams, factions, units, and armies themselves. This would
require not using enums, but it would be easy to implement.

Working on graphics, sound effects, textures, and animations to make the game look visually appealing
is a quality feature that makes the program look much better
but requires a lot of work, however it is something to consider for future projects. We did not create
separate classes for each unit type, rather we assumed they have identical attributes thus we used an
enum instead.

## Questions

Please answer the following questions:

1. In this assignment, the program should follow the Model View Controller (MVC) pattern. Please explain the design of the program in terms of the MVC pattern. Specifically try to answer the following questions:
   - MVC consists of three components: Model, view and controller. Can you please explain the role of each component? Please provide examples of these roles from the assignment. How are these three roles (i.e. Model, view and controller) are implemented in the assignment?
   - MVC enforces special constraints on the dependencies between its three components: Model, view and controller. Please explain these constraints, and why are they important?

___

Answer:\
The model component contains all data and logic within the assignment. For example, the
graph contains within it nodes and edges, which contain armies and events. All logic
that deals with these classes is within the model.

The view gives us a visual representation of part of the model. The different panels and
frames included have graphics that show us for example the coordinates, id, and name of
our nodes.

The controller is responsible for user input and manipulates the model upon certain
actions. We have many buttons in this assignment, and they prompt an action that notifies
the model to change its data and logic in some way.

We implement these three components to separate data, input, and view and make them
independent of one another. For example, we could make it so that a node is moved using
the keyboard rather than the mouse, or we could display the assignment as a text-based game
like with the rpg assignment.

The MVC pattern enforces that the model does not depend on the view or controller. The
model should not be updated from the view. View classes should be updated using the
observer pattern. View should not contain logic that should be in the model. View classes
should not be in the controller. Controller logic, such as action listeners, should not
be in the view.

In general, we want the user to see the view, and use the controller. The controller should
manipulate the model to have some kind of modification in data or logic. The model should
update the view using the observer pattern of the change and expect the view to change
accordingly so that the user sees the correct representation once again.

___

2. The Swing library provides the ability to create nested user interface components. In this assignment, you created multiple JPanel components on the user interface. These contain other user interface components to build up a tree of user interface components.
Which design pattern does Swing implement to create a hierarchy of user interface components? Please explain this pattern and how it is implemented in Swing.

___

Answer: The swing library makes use of the composite design pattern. The pattern is used to create a hierarchy between components. It allows you to organise the UI objects into a tree like structure to represent the part whole hierarchy. This lets you make up components of smaller and smaller pieces, ie Our JFrame is made of up Panels, which are then made up of containers which are then made up of components like JButtons and JLabels. 
___

3. The Observer pattern is useful to implement the MVC pattern. Can you please explain the relationship between the Observer pattern and the MVC pattern?
Please provide an example from the assignment on how the Observer pattern supports implementing the MVC pattern.

___

Answer:\
If there are multiple views all dependent on the same model, it would be difficult to design
with MVC such that all the views are updated automatically. The observer pattern allows for this automatic
updating by storing the views as listeners within the model. We use this in our assignment by making the views
implement an interface such as ```GraphListener``` and store an array of GraphListeners within Graph. These
can then be notified through a for loop that notifies them by calling the method they implement. We are then
able to avoid importing any controller classes (except for the interfaces) and eliminate dependency of the
model on view.

___

## Process evaluation

In general, the assignment was not excessively challenging in terms of code complexity. However, the main difficulty lay in maintaining code organization and consistently adhering to the principles of Model-View-Controller (MVC). Over time, we began to witness the significant benefits of adopting this design pattern in our codebase.
It greatly facilitated the addition of new components to our project and minimized the need for extensive debugging.

We particularly enjoyed utilizing containers to enhance the visual presentation of our program and implementing sound in a manner that was both clean and efficient. Throughout the process, we acquired extensive knowledge about Java and experienced the initial discomfort of embracing design patterns, which ultimately yielded substantial long-term rewards.
## Conclusions

Both of us thoroughly enjoyed working on the assignment. It provided us with immense satisfaction to undertake a larger project that offered a visual representation, unlike the typical input and output tasks we encountered throughout our degree.
Our teamwork was consistently well-organized and highly efficient. We collaborated closely on the assignment, ensuring effective communication and task organization through the use of Trello. Overall, we are extremely pleased with both the assignment itself and the final outcome
