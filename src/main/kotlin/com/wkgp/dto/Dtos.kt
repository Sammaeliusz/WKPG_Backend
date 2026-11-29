package com.wkgp.dto

import java.time.LocalDate
import java.time.LocalTime

data class LoginRequest(
    val email: String,
    val pin: Int
)

data class RegisterRequest(
    val email: String,
    val name: String,
    val pin: Int,
    val maxWeight: Double? = null,
    val prefTime: LocalTime? = null
)

data class PlayerResponse(
    val id: Int,
    val email: String,
    val name: String,
    val maxWeight: Double?,
    val prefTime: LocalTime?
)

data class AddGameToCollectionRequest(
    val name: String,
    val weight: Double,
    val minPlayers: Int,
    val maxPlayers: Int,
    val time: LocalTime,
    val genre: String,
    val coop: Boolean,
    val rating: Int? = null,
    val tags: List<String> = emptyList()
)

data class InstanceResponse(
    val id: Int,
    val ownerId: Int,
    val gameId: Int,
    val gameName: String,
    val available: Boolean,
    val rating: Int?,
    val tags: List<String>
)

data class BoardGameResponse(
    val id: Int,
    val name: String,
    val weight: Double,
    val minPlayers: Int,
    val maxPlayers: Int,
    val time: LocalTime,
    val genre: String,
    val coop: Boolean,
    val tags: List<String>
)

data class TagPreferenceDto(
    val tag: String,
    val like: Boolean
)

data class UpdateAccountPreferencesRequest(
    val maxWeight: Double? = null,
    val prefTime: LocalTime? = null,
    val tagPreferences: List<TagPreferenceDto> = emptyList()
)

data class PlayerScoreRequest(
    val playerId: Int,
    val place: Int,
    val points: Int
)

data class CreatePlayRequest(
    val gameId: Int,
    val playtime: LocalTime,
    val dateOfPlay: LocalDate,
    val scores: List<PlayerScoreRequest>
)

data class ScoreResponse(
    val playerId: Int,
    val playerName: String,
    val place: Int,
    val points: Int
)

data class PlayResponse(
    val id: Int,
    val gameId: Int,
    val gameName: String,
    val playtime: LocalTime,
    val dateOfPlay: LocalDate,
    val scores: List<ScoreResponse>
)

data class CreateBorrowingRequest(
    val instanceId: Int,
    val borrowerId: Int,
    val borrowDate: LocalDate,
    val returnDate: LocalDate? = null
)

data class BorrowingResponse(
    val id: Int,
    val instanceId: Int,
    val gameName: String,
    val ownerId: Int,
    val borrowerId: Int,
    val borrowDate: LocalDate,
    val returnDate: LocalDate?
)

data class PlayerPlayStats(
    val playerId: Int,
    val playerName: String,
    val gamesPlayed: Int,
    val wins: Int,
    val averagePoints: Double
)

data class PlayStatisticsReport(
    val gameId: Int?,
    val from: LocalDate,
    val to: LocalDate,
    val totalPlays: Int,
    val averagePlaytimeMinutes: Double,
    val playerBreakdown: List<PlayerPlayStats>
)

data class GameCollectionStatsItem(
    val gameId: Int,
    val gameName: String,
    val copiesOwned: Int,
    val averageRating: Double?,
    val totalPlays: Int,
    val totalBorrowings: Int
)

data class GameStatisticsReport(
    val playerId: Int,
    val from: LocalDate?,
    val to: LocalDate?,
    val items: List<GameCollectionStatsItem>
)