package com.wkgp

import com.wkgp.dataSources.*
import com.wkgp.model.*
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.sql.Time
import java.time.LocalDate
import kotlin.collections.mutableSetOf

/**
 * Data initializer
 *
 * @constructor Creates a new DataInitializer
 */
@Configuration
class DataInitializer {

    /**
     * Seed database
     *
     * @param playerRepository the player repository
     * @param boardGameRepository the board game repository
     * @param instancesRepository the instances repository
     * @param tagRepository the tag repository
     * @param gameTagRepository the game tag repository
     * @param playsRepository the plays repository
     * @param borrowingsRepository the borrowings repository
     * @return the command line runner
     */
    @Bean
    fun seedDatabase(
        playerRepository: PlayerRepository,
        boardGameRepository: BoardGameRepository,
        instancesRepository: InstancesRepository,
        tagRepository: TagRepository,
        playsRepository: PlaysRepository,
        borrowingsRepository: BorrowingsRepository,
        playerTagRepository: PlayerTagRepository,
        scoresRepository: ScoresRepository
    ) = CommandLineRunner {
        if (playerRepository.count() > 0L) {
            return@CommandLineRunner
        }

        val tag1 = tagRepository.save(Tag(id = 0, content = "Deck-building"))
        val tag2 = tagRepository.save(Tag(id = 0, content = "Imprezowa"))
        val tag3 = tagRepository.save(Tag(id = 0, content = "Przygodowa"))

        val p1 = playerRepository.save(
            Player(
                id = 0,
                email = "adam@example.com",
                name = "AdamStrateg",
                pin = 1234,
                maxWeight = 3.5,
                prefTime = Time.valueOf("02:00:00"),
                friends = mutableSetOf(),
                playerTags = mutableSetOf()
            )
        )

        val p2 = playerRepository.save(
            Player(
                id = 0,
                email = "ewa@example.com",
                name = "EwaEuro",
                pin = 5678,
                maxWeight = 4.0,
                prefTime = Time.valueOf("03:00:00"),
                friends = mutableSetOf(p1),
                playerTags = mutableSetOf()
            )
        )

        val p3 = playerRepository.save(
            Player(
                id = 0,
                email = "tomek@example.com",
                name = "TomekKostka",
                pin = 0,
                maxWeight = 2.5,
                prefTime = Time.valueOf("01:00:00"),
                friends = mutableSetOf(p1),
                playerTags = mutableSetOf()
            )
        )
        p1.playerTags?.add(PlayerTag(0, tag1, true))
        p2.playerTags?.add(PlayerTag(0, tag2, false))
        p2.playerTags?.add(PlayerTag(0, tag3, true))
        val g1 = boardGameRepository.save(
            BoardGame(
                id = 0,
                name = "Diuna: Imperium",
                weight = 3.04,
                minPlayers = 1,
                maxPlayers = 4,
                time = Time.valueOf("02:00:00"),
                genre = "STRATEGICZNA",
                coop = false,
                gameTags = mutableSetOf(tag1, tag2)
            )
        )
        val g2 = boardGameRepository.save(
            BoardGame(
                id = 0,
                name = "Tajniacy",
                weight = 1.26,
                minPlayers = 2,
                maxPlayers = 8,
                time = Time.valueOf("00:00:15"),
                genre = "IMPREZOWA",
                coop = true,
                gameTags = mutableSetOf(tag3)
            )
        )

        val inst1 = instancesRepository.save(
            Instance(id = 0, player = p1, game = g1, available = true, rating = 9.0, gameTags = mutableSetOf(tag1, tag2))
        )
        val inst2 = instancesRepository.save(
            Instance(id = 0, player = p1, game = g2, available = false, rating = 8.0, gameTags = mutableSetOf(tag1))
        )

        borrowingsRepository.save(
            Borrowing(
                id = 0,
                game = inst2,
                borrower = p3,
                borrowDate = LocalDate.now().minusDays(5),
                returnDate = LocalDate.now().plusDays(9)
            )
        )
        val s1 = scoresRepository.save(Score(0, p1, 1, 17))
        val s2 = scoresRepository.save(Score(0, p2, 2, 15))
        playsRepository.save(
            Play(
                id = 0,
                game = inst1,
                playtime = Time.valueOf("01:00:00"),
                dateOfPlay = LocalDate.now().minusDays(2),
                //players = mutableListOf(p1, p2, p3),
                scores = mutableListOf(s1, s2)
            )
        )
    }
}
