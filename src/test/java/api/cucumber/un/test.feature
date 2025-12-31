Feature: Post feature of Facebook
  This will test the post functionality on the user wall
Scenario: Post a video on user wall
Given user should be logged in
And should be present on the wall
When the user types the Youtube link in the text box
And clicks on the Post button
Then the video should get posted on the wall
And the video should have proper Thumbnail