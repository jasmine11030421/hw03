# Assignment 03: GitHub Process and the Composite Pattern

**Group Members:** (name - x500)
 * (Member 1)
 * (Member 2)
 * (Member 3)

## Goal

The goal of this lab is to practice following the GitHub Flow process described in class to implement a simple Computer Aided Design (CAD) application.  **For this assignment, you are encouraged to work together with 2 or 3 other classmates.  Each person must follow the GitHub Flow process to get full credit. You may work individually on this assignment if you prefer, but you still need to follow the process.**

## What You Will Learn

1. Practice following the GitHub Flow process with other students in your lab.
2. How to create branches, submit pull requests, review code, and merge changes into a GitHub repository.
3. How to work with and implement the Composite Pattern.
4. Explore an application in using hierarchical data.

## What's in Assignment 03

- `ModelPart.java`: The node that represents the composite pattern in CAD software.
- `Program.java`: The program that runs a simple program that outputs Model Parts in a hierarchy.

## Overview

In this assignment, we will learn about working with hierarchical models, useful for many computer aided design (CAD) applications.  For example, imagine you wanted to use a computer to design a jet engine, which is made up of many parts within parts within parts (see Figure 1).  Inside the program it must keep track of this hierarchy and we must be able to access the different parts.  Hierarchical structures allow us to work on smaller parts of the complicated model and aggregate them into a bigger model.


<img src="images/engine.png">

**Figure 1** - A jet engine model with complicated parts within parts within parts.

For our assignment, we are investigating a simpler problem: “How to model the parts of an airplane”.  Figure 2, shows the parts of an airplane we would like to build into an airplane model (which is also a part).

<img src="images/airplane.png">

**Figure 2** - The parts of an airplane.

We are defining the hierarchy as follows for this assignment:

__Airplane Hierarchy__
* Airplane
  * Fuselage
    * Cockpit
    * Cabin
  * Wings
    * Left Wing
      * Engine 1
      * Engine 2
      * Flaps
      * Aileron
    * Right Wing
      * Engine 1
      * Engine 2
      * Flaps
      * Aileron
  * Tail
    * Tailplane
    * Elevator
    * Rudder
    * Fin

This assignment is divided into two parts as described below.  Each part builds on top of the other.

### 1. Application Information

The program, implemented in `Program.java` builds the airplane hierarchy using the `ModelPart` class where a `ModelPart` can have other child `ModelParts` (i.e. the Composite Pattern).  Parts can also have properties.  Study `Program.java` and make sure you understand what is going on.  Here is an example of building the airplane hierarchy from `Program.java`:

```
ModelPart airplane = new ModelPart("Airplane");
airplane.addChild(new ModelPart("Fuselage"));
airplane.addChild(new ModelPart("Wings"));
airplane.addChild(new ModelPart("Tail"));

ModelPart fueslage = airplane.getPart("Fuselage");
fueslage.addChild(new ModelPart("Cockpit"));
fueslage.addChild(new ModelPart("Cabin"));

ModelPart wings = airplane.getPart("Wings");
wings.addChild(createWing("LeftWing"));
wings.addChild(createWing("RightWing"));

ModelPart tail = airplane.getPart("Tail");
tail.addChild(new ModelPart("Tailplane"));
tail.addChild(new ModelPart("Elevator"));
tail.addChild(new ModelPart("Rudder"));
tail.addChild(new ModelPart("Fin"));
```

### 2. Getting Started

**Clone**

You will need to first clone your repository to your local system and navigate to the folder using the following commands:

```
git clone git@github.com:csci2081-f26/<repository> hw03
cd hw03
```

**Build**

Build the repository by compiling all the java files to class files:

```
javac *.java
```

**Run**

Run the program:

```
java Program
```

### 3. GitHub Flow Process

For this assignment, you will need to follow the GitHub Flow Process.  You will be graded on both the completion of the project (submitting your correct code through GitHub) and for following the process correctly.  Together, you are required to follow the [GitHub Flow Process](https://docs.github.com/en/get-started/using-github/github-flow) to complete the assignment, which is described below:

1. **Log an Issue**
2. **Assign the Issue**
3. **Create a Branch**
4. **Make Changes**
5. **Create a Pull Request**
6. **Address Review Comments**
7. **Merge the Pull Request**
8. **Delete the Branch**

### 4. Practice: GitHub Flow

Let's follow this process to add your name to the `README.md`.

#### 1. Log an Issue

Create an issue on the GitHub repository for Assignment 02 for adding our names and x500 to the `README.md`.  Let's name the issue `Add names to README.md`.  Give the issue a description based on the details above.  This way you we will know who worked together.

#### 2. Assign the Issue

Assign the issue to a person (it could be yourself).

#### 3. Create a Branch

On one machine, create a branch from `main` to fix the issue.  The following command creates a branch and checks it out:

```
git checkout -b add_names
```

You can see that you are now in a different branch with the following commands:

```
# See the branches - it should show that you are in the **add_names**
git branch

# See the current file status - everything should be Unmodified
git status

# See the git log - It should show your current commit and your branch pointing to that commit.
git log
```

As a group, you will make changes and fix the issue on this branch.

#### 4. Make Changes

Now that you are in a separate branch, you should fix the issue together on your local repository.  You will need to add and commit these issues through `git`:

```
# First add the names to the README.md locally

# Stage and commit the names:
git add README.md
git commit -m "Updated README.md with names."
```

#### 5. Create a Pull Request

After making these changes, we will need to commit, push to GitHub, and create a pull request.  Let's start by seeing the status:

```
% git status
On branch add_names

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   README.md
```

The **modified** state means that there are changes in these files that need to be **staged** (or combined into one atomic commit) before they can be committed.  Let's stage the files through the `git add <file>` command.  You can add each file individually, or add all files with `git add .`.  Run the following to see that the files have been staged.

```
% git add .
% git status
On branch add_names

Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        modified:   README.md
```

Notice that these files have been staged and are ready for commit.  Let's commit the change:

```
% git commit -m "Updated README.md with names."
```

Now we are ready to push to GitHub:

```
# git push <remote> <branch>
git push origin add_names
```

Navigate to GitHub and verify that the branch exists.  Now we will create a pull request.

* Navigate to your `add_names` branch and click "Contribute -> Open Pull Request".
* Create a title and description.
* In the description [link the pull request](https://docs.github.com/en/issues/tracking-your-work-with-issues/using-issues/linking-a-pull-request-to-an-issue) to the issue you opened earlier by writing `fixes #2` (assuming the issue you logged was issue number 2).
* Open the pull request.
* Assign to the other group members as the reviewers (if you are working with others).  (GitHub allows you to enforce reviews on pull requests.  See how to configure [protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches#require-pull-request-reviews-before-merging) for more details.)

#### 6. Address Review Comments

The reviewer should now look at the changes in the the pull request.  There are two options:

  * __Suggest Changes__ - Reviewers can and should suggest changes in a pull request.  This is where most interaction takes place in the modern workflow.  It also enables mentorship and high-quality code.  It is good to suggest changes here.
  * __Approve Pull Request__ - If everything looks good, the approver(s) can approve the pull request and mark it as ready to be merged.

#### 7. Merge the Pull Request

Merge the pull request!  This will push your changes into the main branch.  Now we need to update our local main branch and prepare for the next fix.  On your local system you can get the latest:

```
# Go back to the main branch
git checkout main

# Pull in the latest changes
git pull origin main

# Notice that you have the latest history
git log
```

Congratulations!  You are now ready to start working on your next issue.

## Assignment 03 Task - Implement the Model Part

As a group, you are to implement the `ModelPart.java` class so that the program output below is achieved.  You will divide up the work (dividing by methods is a good approach).  **Each group member should follow the GitHub Flow Process described above to implement this assignment.**  Be sure you understand how to follow the process correctly!

### Implementing the ModelPart.java class

Inside ModelPart.java there are 8 methods that need to be implemented:
    
   1. ModelPart(String name);
   2. void setName(String name);
   3. String getName();
   4. void addChild(ModelPart part);
   5. ModelPart getPart(String partName);
   6. String toJSON();
   7. String getPropertyValue(String key);
   8. void addProperty(String key, String val);

* There is a description of each method inside ModelPart.java.  This will detail what each method should do.
* The implementation will be inside ModelPart.java where each method is simply skeleton code.
* The methods 1-8 are generally ordered by increasing complexity.
* To add quotes around a String within a String for JSON formatting, you can use the escape character `"\""` (e.g. `String str = "String with \"quotes\"";`).
* Below, in the example output, it shows what the JSON should look like.  Here is a reference link for understanding the useful JSON format: https://www.w3schools.com/whatis/whatis_json.asp
* To understand what to implement, be sure to look through each method in the `ModelPart.java`.

### Expected Output

Below is the expected output for the program once the `ModelPart` class is correctly implemented.

```
Airplane
   Fuselage
      Cockpit
      Cabin
   Wings
      LeftWing
         Tailplane
         Elevator
         Rudder
         Fin
      RightWing
         Tailplane
         Elevator
         Rudder
         Fin
   Tail
      Tailplane
      Elevator
      Rudder
      Fin
{"name":"Airplane","children":[{"name":"Fuselage","children":[{"name":"Cockpit","width":"15","length":"15"},{"name":"Cabin","windows":"25","seats":"250"}]},{"name":"Wings","children":[{"name":"LeftWing","children":[{"name":"Engine 1"},{"name":"Engine 2"},{"name":"Flaps"},{"name":"Aileron"}]},{"name":"RightWing","children":[{"name":"Engine 1"},{"name":"Engine 2"},{"name":"Flaps"},{"name":"Aileron"}]}]},{"name":"Tail","children":[{"name":"Tailplane"},{"name":"Elevator"},{"name":"Rudder"},{"name":"Fin"}]}]}

LeftWing
   Engine 1
   Engine 2
   Flaps
   Aileron
{"name":"LeftWing","children":[{"name":"Engine 1"},{"name":"Engine 2"},{"name":"Flaps"},{"name":"Aileron"}]}

Cabin
{"name":"Cabin","windows":"25","seats":"250"}

Tail
   Tailplane
   Elevator
   Rudder
   Fin
{"name":"Tail","children":[{"name":"Tailplane"},{"name":"Elevator"},{"name":"Rudder"},{"name":"Fin"}]}
```

If the methods in the `ModelPart` class are implemented correctly, and the `Program` gives the output above, you have completed the assignment.

## Assignment Checklist

- [ ] All group members are listed in the `README.md`
- [ ] The GitHub Flow Process was followed by each group member for changes.
- [ ] The program output looks like the output displayed above.
- [ ] There should be multiple pull requests that have been merged into the `main` branch.
