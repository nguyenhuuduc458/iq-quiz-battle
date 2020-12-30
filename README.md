# MoMo Game: Online IQ Quiz Battle

A client–server quiz game written in Java Swing. Two players are matched in real time and race to answer IQ questions. The server keeps scores and rankings in MySQL. Admins manage questions, game rules and users from the server's own GUI.

## Features

### Client
- Register with email OTP verification, then log in.
- Waiting room: update your profile and find an opponent.
- Matching room: play a timed match of IQ questions against the opponent.
- IQ test mode for practice.
- Leaderboard, and a detail view for each player.
- Settings for the server host and port.

### Server
- Multi-client socket server that handles login, matchmaking, matches and results.
- Question management: questions can also be imported from an online IQ test page with jsoup.
- Rule management: wait time to join a match, time per answer, number of questions, and points per win.
- User management and statistics: matches, wins and win streaks.

## Architecture

```
Client/   Swing client (GUI forms + Socket/ClientManager)
Server/   Swing server app: socket server, message processor, BUS and DAO layers
Utils/    Shared library: DTOs, request/response models, encryption, helpers, constants
momogame.sql   MySQL schema and data
```

- Client and server send JSON messages (Gson) over TCP sockets. Messages are encrypted with TripleDES, and passwords are hashed with MD5.
- On the server side the layers are **GUI → BUS → DAO → MySQL**.
- Database tables: `tblmember`, `tblmatch`, `tblmatchresult`, `tblquestion`, `tblanswer`, `tblrule`.

## Default game rules

| Rule | Default |
|---|---|
| Wait time to join a match | 60 s |
| Time per answer | 10 s |
| Questions per match | 5 |
| Points for a win | 80 |

Admins can change these rules from the server's Rule Management screen.

## Tech stack

- Java (Swing, NetBeans GUI forms)
- TCP sockets, Gson, Joda-Time
- MySQL with Connector/J 8.0
- JavaMail for OTP emails, jsoup for importing questions, JCalendar

## Getting started

1. Clone the repository:
   ```bash
   git clone https://github.com/nguyenhuuduc458/momogame.git
   ```
2. Import `momogame.sql` into MySQL as a database named `momogame`. By default the server connects as `root` with no password on `localhost:3306`; you can change this in `Server/DAO/DatabaseManager.java`.
3. Open `Utils`, `Server/MoMoApp` and `Client` in NetBeans or IntelliJ IDEA, and add the jars in each `libs/` folder to the classpath.
4. Set the sender email for OTP in `Utils/src/utils/Env/Const.java`.
5. Start the server (`Server.java`, port `10000`), then run one or more clients.

## Team

- Nguyễn Hữu Đức
- Mạc Vĩ Hào

## License

[MIT](LICENSE) © 2020 Nguyễn Hữu Đức
