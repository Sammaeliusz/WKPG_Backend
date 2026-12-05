package com.wkgp

import com.wkgp.dataSources.*
import com.wkgp.model.*
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.time.LocalTime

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
    @Transactional
    fun seedDatabase(
        playerRepository: PlayerRepository,
        boardGameRepository: BoardGameRepository,
        instancesRepository: InstancesRepository,
        tagRepository: TagRepository,
        gameTagRepository: GameTagRepository,
        playsRepository: PlaysRepository,
        borrowingsRepository: BorrowingsRepository
    ) = CommandLineRunner {
        if (playerRepository.count() > 0L) {
            return@CommandLineRunner
        }

        val tag1 = tagRepository.save(Tag(content = "Deck-building"))
        val tag2 = tagRepository.save(Tag(content = "Imprezowa"))
        val tag3 = tagRepository.save(Tag(content = "Przygodowa"))

        val p1 = playerRepository.save(
            Player(
                email = "adam@example.com",
                name = "AdamStrateg",
                pin = 1234,
                maxWeight = 3.5,
                prefTime = LocalTime.parse("02:00:00")
            )
        )

        val p2 = playerRepository.save(
            Player(
                email = "ewa@example.com",
                name = "EwaEuro",
                pin = 5678,
                maxWeight = 4.0,
                prefTime = LocalTime.parse("03:00:00"),
                friends = mutableSetOf(p1)
            )
        )

        val p3 = playerRepository.save(
            Player(
                email = "tomek@example.com",
                name = "Tomek Kostka",
                pin = 0,
                maxWeight = 2.5,
                prefTime = LocalTime.parse("01:00:00"),
                friends = mutableSetOf(p1)
            )
        )

        p1.playerTags.add(
            PlayerTag(
                id = PlayerTagId(playerId = p1.id!!, tagId = tag1.id!!),
                player = p1,
                tag = tag1,
                like = true
            )
        )
        p2.playerTags.add(
            PlayerTag(
                id = PlayerTagId(playerId = p2.id!!, tagId = tag2.id!!),
                player = p2,
                tag = tag2,
                like = false
            )
        )
        p2.playerTags.add(
            PlayerTag(
                id = PlayerTagId(playerId = p2.id!!, tagId = tag3.id!!),
                player = p2,
                tag = tag3,
                like = true
            )
        )
        playerRepository.saveAll(listOf(p1, p2))

        val g1 = boardGameRepository.save(
            BoardGame(
                name = "Diuna: Imperium",
                weight = 3.04,
                minPlayers = 1,
                maxPlayers = 4,
                time = LocalTime.parse("02:00:00"),
                genre = "STRATEGICZNA",
                coop = false
            )
        )
        val g2 = boardGameRepository.save(
            BoardGame(
                name = "Tajniacy",
                weight = 1.26,
                minPlayers = 2,
                maxPlayers = 8,
                time = LocalTime.parse("00:00:15"),
                genre = "IMPREZOWA",
                coop = true
            )
        )

        val inst1 = instancesRepository.save(
            Instance(player = p1, game = g1, available = true, rating = 9)
        )
        val inst2 = instancesRepository.save(
            Instance(player = p1, game = g2, available = false, rating = 8)
        )

        gameTagRepository.saveAll(
            listOf(
                GameTag(game = g1, tag = tag1, instance = inst1),
                GameTag(game = g1, tag = tag2, instance = inst1),
                GameTag(game = g2, tag = tag3, instance = null),
                GameTag(game = g2, tag = tag1, instance = inst2)
            )
        )

        borrowingsRepository.save(
            Borrowing(
                game = inst2,
                borrower = p3,
                borrowDate = LocalDate.now().minusDays(5),
                returnDate = LocalDate.now().plusDays(9)
            )
        )

        val play1 = Play(
            game = g1,
            playtime = LocalTime.parse("01:00:00"),
            dateOfPlay = LocalDate.now().minusDays(2)
        )
        play1.scores.addAll(
            listOf(
                Score(
                    id = ScoreId(playerId = p1.id!!),
                    play = play1,
                    player = p1,
                    place = 1,
                    points = 17
                ),
                Score(
                    id = ScoreId(playerId = p2.id!!),
                    play = play1,
                    player = p2,
                    place = 2,
                    points = 15
                )
            )
        )
        playsRepository.save(play1)
    }
}