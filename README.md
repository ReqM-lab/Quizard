# Quiz Race

A two-player quiz racing game made in Java (Swing). Both players share one keyboard and race to answer questions first. Questions are stored in Google Drive.

## Team
- Name 1: game screen and key controls
- Name 2: menus and question editor
- Name 3: saving questions and Google Drive

## How to run
1. Install Java (JDK).
2. Clone this repo.
3. Open the folder in VS Code and run `Main.java`.

## Controls
- Player 1: A S D F
- Player 2: H J K L

## FIles and work seperations
File                            Jobs                                        Owner
_______________________________________________________________________________________
Main.java                       Only start game                             Together
Question.java                   Questions vars and call functions           Together
Player.java                     PLayer and Score var and functions          Together
GameFrame.java                  The window and switching screen             B
menuPanel.java                  Main menu                                   B
editorPanel.java                Creating and editing questions              B
resultPanel.java                Winner Screen                               B
gamePanel.java                  Quiz, timers, key binds,...                 A
QuestionStorage.java            Loading and saving to files                 C
DriveService.java               Google drive upload and download            C
