package com.rankup;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import org.springframework.stereotype.Service;

@Service
public class LeaderboardService {

    private final PlayerRepository repository;

    public LeaderboardService(PlayerRepository repository) {
        this.repository = repository;
    }

    // PriorityQueue (max-heap): player with the highest score comes first.
    public List<Player> getTopPlayers(int limit) {
        PriorityQueue<Player> heap = new PriorityQueue<>(
            Comparator.comparingInt(Player::getPoints).reversed()
                .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER)
        );

        // Load players from the database into the heap.
        heap.addAll(repository.findAll());

        // Remove players from the heap in ranking order.
        List<Player> result = new ArrayList<>();
        while (!heap.isEmpty() && result.size() < limit) {
            result.add(heap.poll());
        }
        return result;
    }

    // HashMap: quickly find a player by ID after loading the player records.
    public Player findPlayerById(Long id) {
        Map<Long, Player> playerMap = new HashMap<>();

        for (Player player : repository.findAll()) {
            playerMap.put(player.getId(), player);
        }

        return playerMap.get(id);
    }

    public void addPlayer(String name, int points) {
        repository.save(new Player(name.trim(), points));
    }

    public void updatePoints(Long id, int points) {
        Player player = findPlayerById(id);
        if (player == null) {
            throw new IllegalArgumentException("Player not found");
        }
        player.setPoints(points);
        repository.save(player);
    }

    public void deletePlayer(Long id) {
        repository.deleteById(id);
    }
}
