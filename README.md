# TypeHard

TypeHard is a Java Swing typing trainer with account management, difficulty modes, scoring and leaderboard screens. The application was built as a full-screen desktop experience with custom visual assets and a socket-based client/server protocol.

## Highlights

- Full-screen Java Swing interface
- Login and registration screens
- User profile editing and account deletion flow
- Three typing difficulty modes: easy, medium and hard
- Timed typing challenge with live input checking
- Score calculation based on selected mode, submitted text and completion time
- Personal score screen after each challenge
- Global leaderboard views by difficulty
- Ranking tables styled with custom renderers
- Custom background graphics for login, home, game, ranking and profile screens
- Socket communication with a backend server using text commands

## Application Flow

1. The user logs in or creates an account.
2. The home screen lets the user choose a difficulty level.
3. The client requests the text for the selected mode from the server.
4. A timer starts while the user types the displayed text.
5. When submitted, the client sends the mode, typed text and elapsed time to the server.
6. The server returns a calculated score.
7. The application loads the user's ranking and the global leaderboards.

## Client/Server Protocol

The client communicates through a TCP socket on `localhost:12345`. It sends command strings such as:

- `login`
- `register`
- `calculate_score`
- `get_classifica`
- `get_all_classifiche`
- `get_user_data`
- `update_user`
- `delete_user`

## Tech Stack

- Java
- Swing
- TCP sockets
- NetBeans GUI builder
- Custom raster UI assets

## Notes

This repository contains the desktop client. The UI and protocol are designed for a companion server that handles authentication, text delivery, score calculation and leaderboard persistence.
