# SWEN20003 Semester 1, 2026
# Project 2
# Shadow Aliens

## Running Instructions
* Build System: Maven
* JDK: java 25 

## Assumptions
* When user switch from either start screen or end screen to battle screen, 
the player ship's x-position is always back to the half of window's width.
* The effect of a powerup is continuous from one wave to another.
* The shooting cooldown for the player ship is reset to initial state
(i.e. the player can shoot at frame 0) after each wave.
* The arrival position for every enemy and powerup 
depends on the height of their individual image.
(i.e. the reference to each individual image height is hard coded, 
but the window's height is not)
## AI Statement
I acknowledge the use of Claude [claude.ai] to 
help me debug my code in the battle screen class and provide 
a way to switch between different game screens.

I used it to analyse sections of my code and to identify potential weaknesses. 
In addition, I also used it to find out a way to switch between different game screens, 
where it suggested me to use enum.

A full record of prompts and outputs is available upon request.

## Code References
* None
## Design Report
* Extension: 
* In Project 1's code, I did not group up the action for drawing entities on the window. 
Since I identified it in Project 2A, I create a class called Drawing in Project 2B. Therefore, 
all the bagel.Image variables that were created in ShadowAlien class were all encapsulate into the Drawing class. 
I also did a further generalisation on the Drawing class where it can also draw the texts that need to be drawn on the window, 
with this generalisation, it increases the readability of my code, and this Drawing class also satisfy the single responsibility principle 
where it only responsible for drawing entities/texts on the window. Furthermore, Drawing class is also a delegation of drawing entities.
* Not only the Drawing class and the Position class encapsulate the representation of entities on the window, 
I also implements both interfaces and inheritance. For inheritance, I used it on enemy ships, projectiles, powerups, dev-mode controls, and explosions. 
By using inheritance, I can reduce redundant duplicated code in each subclass. For example, if I did not create a EnemyShip superclass, 
I would have to write the same methods in current EnemyShip class in ShootingEnemy and StrafingEnemy class, 
I would also have to create a RegularEnemy class if inheritance was not used. 
* I also utilised a composition relationship between ShootingEnemy class and EnemyProjectile class as well as BattleScreen and PauseScreen class.
With those composition relationships, I can prevent EnemyProjectile from been used else where other than shooting enemy. 
This would increase the coupling of my code in ShootingEnemy, which may not be a good design. 
However, this composition relationship can also increase the encapsulation of ShootingEnemy. 
* 
* Outcome: 
* With the inheritance mentioned above, if a new type of enemy/projectile/powerup need to be added, 
the amount of new code would be reduced compared to Project 1's design. Therefore, this also increases the cohesion of my code 
as each enemy class can be more focused on the functionality of each type of enemy. 
* By creating the Drawing class, 
this increases the modularity of my code where if there are more entities that need to be shown on the window, 
those new entities can always delegate drawing on window action onto Drawing class. 
In addition, since my Drawing class also utilise Position class that I created, 
even though it increases the coupling of my code, but the new entities can also delegate movements on the window onto Drawing class, 
which increases the cohesion of those new entity classes.
## Design Report References
* None