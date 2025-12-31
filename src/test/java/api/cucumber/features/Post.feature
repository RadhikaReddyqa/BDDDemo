Feature: Post feature of Facebook
          This will test the post functionality on the user wall
Scenario: Post a text on user wall
          Given user should be logged in
          And should be present on the wall
          When the user types the text in the text box
          And clicks on the Post button
          Then the message should get posted on the wall
