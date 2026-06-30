package com.example.connect4app.model

data class GameState(
    var currentPlayer: Player,
    var moveCount: Int,
    var isGameOver: Boolean,
    var winner: Player? // if 'draw' occurs, winner = null
)
