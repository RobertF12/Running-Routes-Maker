# Running-Routes-Maker
About:

An app that allows the user to draw out routes for running on a world map, and see the distance it covers. This allows for planning ahead for starting and ending at preferred locations.
The user can also access these routes to run and display their live location, distance traveled , etc. like a personal fitness app. 

Installation and Application:

Download and unzip Running-Routes-Maker.zip.
Navigate to folder directory in terminal.

Sign up to https://account.mapbox.com/ and retrieve your API Key (begins with pk.---)

Enter your key into terminal using:

- Mac/Linux: export MAPBOX_TOKEN=pk.your_token_here
- Windows PowerShell: $env:MAPBOX_TOKEN="pk.your_token_here"
- Windows cmd: set MAPBOX_TOKEN=pk.your_token_here

Run: 
    docker compose up --build

Open http://http://localhost:8080/

Crtl + C in terminal to exit.

System Diagram
<img width="722" height="572" alt="Running Routes Flowchart drawio" src="https://github.com/user-attachments/assets/f5a1d1ce-5814-4960-b6ba-0baa49e25a05" />


Future Plans:

Eisenhower Matrix
<img width="566" height="344" alt="image" src="https://github.com/user-attachments/assets/9a01b0bb-e047-426d-a936-c05d2735a0d0" />

Tech Stack:
Written with JavaScript
Applications used:

- https://console.mapbox.com/
Library used to display world map, allow for pin dropping, etc.

- https://spring.io/projects/spring-boot
Basic set of libraries which allows for easy web application creation.

Milestones:
- Figure out how to output a map of a specified location
- Figure out how to create a route from point A to B
- Chain together routes to draw a custom route
- Be able to backtrack / remove sections of the route
- Display the distance it covers
- Save each route in a local file
- Display live location across a route
- Show the distance traveled and distance left
