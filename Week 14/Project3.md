Project 3 specification

We are building a painting tool in Java, using the Processing library as an import through Maven. So far, we have used object-oriented programming in order to define multiple brush types with different behaviors.

For this project, you will write a painting application with save and load functionality. Include documentation in a `README.md` at the root of your folder, alongside `pom.xml`. 

Please answer the three reflection prompts, - one or two sentences each is plenty, - regardless of whether you attempt to feature. You should attempt at least one of the three features, and tell me which one; or devise your own.

Submit the folder with your Maven project through Git by the start of class on Wednesday, December 2nd. 

1.
Define four brush types. The user should be able to switch between the four brushes, but no on-screen GUI is required.

You are welcome to re-use your Project 2 brush; if you do, make a change to it, such as adding color or rotation. If you contributed one of the community brushes, you might end up with three brushes in this case.

Reflection prompt:  

Try drawing a palette GUI that shows the user which brush they are currently using. What icon would be most appropriate for each brush? How will you show which icon is selected?

2.
Serialize the canvas to a CSV file. You do not need to provide a save dialog; a single savefile location is enough.

At a minimum, save the position and any fixed features (like the size) of each Brush instance. Make sure each Brush saves its type, too. Otherwise you won't be able to load the correct Brush subclass.

Reflection prompt:  

You can also save animation state. This will make your serialization function more complex, but sketches will be preserved more faithfully. Watch out for numbers that increase unboundedly; what happens when they exceed MAX_VALUE?

3.
Read the CSV with loadTable(), one of the built-in functions belonging to Processing's PApplet class. Your main application extends the PApplet, so you have access to this method.

You will need to iterate over the Table to produce an ArrayList<Brush> with each of the appropriate Brush types.
https://processing.org/reference/loadTable_.html

Reflection prompt:  

Add a key binding so that your user can reload the savefile without reloading their entire sketch. Under what circumstances would the user be able to change the savefile without going through your 'save CSV' function?