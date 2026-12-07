package com.wkgp.dto

import java.time.LocalDate
import java.time.LocalTime

/**
 * Login request
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new LoginRequest
 * @property email
 * @property pin
 */
data class LoginRequest(
    val email: String,
    val pin: Int
)

/**
 * Adds the register request
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new RegisterRequest
 * @property email
 * @property name
 * @property pin
 * @property maxWeight the max weight
 * @property prefTime the pref time
 */
data class RegisterRequest(
    val email: String,
    val name: String,
    val pin: Int,
    val maxWeight: Double? = null,
    val prefTime: LocalTime? = null
)

/**
 * Player response
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new PlayerResponse
 * @property id
 * @property email
 * @property name
 * @property maxWeight the max weight
 * @property prefTime the pref time
 */
data class PlayerResponse(
    val id: Int,
    val email: String,
    val name: String,
    val maxWeight: Double?,
    val prefTime: LocalTime?
)

/**
 * Adds the game to collection request
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new AddGameToCollectionRequest
 * @property name
 * @property weight
 * @property minPlayers the min players
 * @property maxPlayers the max players
 * @property time
 * @property genre
 * @property coop
 * @property rating
 * @property tags
 */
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

/**
 * Instance response
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new InstanceResponse
 * @property id
 * @property ownerId the owner id
 * @property gameId the game id
 * @property gameName the game name
 * @property available
 * @property rating
 * @property tags
 */
data class InstanceResponse(
    val id: Int,
    val ownerId: Int,
    val gameId: Int,
    val gameName: String,
    val available: Boolean,
    val rating: Int?,
    val tags: List<String>
)

/**
 * Board game response
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new BoardGameResponse
 * @property id
 * @property name
 * @property weight
 * @property minPlayers the min players
 * @property maxPlayers the max players
 * @property time
 * @property genre
 * @property coop
 * @property tags
 */
data class BoardGameResponse(
    val id: Int,
    val name: String,
    val weight: Double,
    val minPlayers: Int,
    val maxPlayers: Int,
    val time: LocalTime,
    val genre: String,
    val coop: Boolean,
    val tags: List<String>,
    val owners: List<String> = emptyList()
)

/**
 * Tag preference
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new TagPreferenceDto
 * @property tag
 * @property like
 */
data class TagPreferenceDto(
    val tag: String,
    val like: Boolean
)

/**
 * Sets the account preferences request
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new UpdateAccountPreferencesRequest
 * @property maxWeight the max weight
 * @property prefTime the pref time
 * @property tagPreferences the tag preferences
 */
data class UpdateAccountPreferencesRequest(
    val maxWeight: Double? = null,
    val prefTime: LocalTime? = null,
    val tagPreferences: List<TagPreferenceDto> = emptyList()
)

/**
 * Player score request
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new PlayerScoreRequest
 * @property playerId the player id
 * @property place
 * @property points
 */
data class PlayerScoreRequest(
    val playerId: Int,
    val place: Int,
    val points: Int
)

/**
 * Creates a new play request
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new CreatePlayRequest
 * @property gameId the game id
 * @property playtime
 * @property dateOfPlay the date of play
 * @property scores
 */
data class CreatePlayRequest(
    val gameId: Int,
    val playtime: LocalTime,
    val dateOfPlay: LocalDate,
    val scores: List<PlayerScoreRequest>
)

/**
 * Score response
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new ScoreResponse
 * @property playerId the player id
 * @property playerName the player name
 * @property place
 * @property points
 */
data class ScoreResponse(
    val playerId: Int,
    val playerName: String,
    val place: Int,
    val points: Int
)

/**
 * Play response
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new PlayResponse
 * @property id
 * @property gameId the game id
 * @property gameName the game name
 * @property playtime
 * @property dateOfPlay the date of play
 * @property scores
 */
data class PlayResponse(
    val id: Int,
    val gameId: Int,
    val gameName: String,
    val playtime: LocalTime,
    val dateOfPlay: LocalDate,
    val scores: List<ScoreResponse>
)

/**
 * Creates a new borrowing request
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new CreateBorrowingRequest
 * @property instanceId the instance id
 * @property borrowerId the borrower id
 * @property borrowDate the borrow date
 * @property returnDate the return date
 */
data class CreateBorrowingRequest(
    val instanceId: Int,
    val borrowerId: Int,
    val borrowDate: LocalDate,
    val returnDate: LocalDate? = null
)

/**
 * Borrowing response
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new BorrowingResponse
 * @property id
 * @property instanceId the instance id
 * @property gameName the game name
 * @property ownerId the owner id
 * @property borrowerId the borrower id
 * @property borrowDate the borrow date
 * @property returnDate the return date
 */
data class BorrowingResponse(
    val id: Int,
    val instanceId: Int,
    val gameName: String,
    val ownerId: Int,
    val borrowerId: Int,
    val borrowDate: LocalDate,
    val returnDate: LocalDate?
)

/**
 * Player play stats
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new PlayerPlayStats
 * @property playerId the player id
 * @property playerName the player name
 * @property gamesPlayed the games played
 * @property wins
 * @property averagePoints the average points
 */
data class PlayerPlayStats(
    val playerId: Int,
    val playerName: String,
    val gamesPlayed: Int,
    val wins: Int,
    val averagePoints: Double
)

/**
 * Play statistics report
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new PlayStatisticsReport
 * @property gameId the game id
 * @property from
 * @property to
 * @property totalPlays the total plays
 * @property averagePlaytimeMinutes the average playtime minutes
 * @property playerBreakdown the player breakdown
 */
data class PlayStatisticsReport(
    val gameId: Int?,
    val from: LocalDate,
    val to: LocalDate,
    val totalPlays: Int,
    val averagePlaytimeMinutes: Double,
    val playerBreakdown: List<PlayerPlayStats>
)

/**
 * Game collection statistics item
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new GameCollectionStatsItem
 * @property gameId the game id
 * @property gameName the game name
 * @property copiesOwned the copies owned
 * @property averageRating the average rating
 * @property totalPlays the total plays
 * @property totalBorrowings the total borrowings
 */
data class GameCollectionStatsItem(
    val gameId: Int,
    val gameName: String,
    val copiesOwned: Int,
    val averageRating: Double?,
    val totalPlays: Int,
    val totalBorrowings: Int
)

/**
 * Game statistics report
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new GameStatisticsReport
 * @property playerId the player id
 * @property from
 * @property to
 * @property items
 */
data class GameStatisticsReport(
    val playerId: Int,
    val from: LocalDate?,
    val to: LocalDate?,
    val items: List<GameCollectionStatsItem>
)