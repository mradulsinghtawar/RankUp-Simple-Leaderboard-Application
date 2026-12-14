package com.rankup;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlayerController {

    private final LeaderboardService leaderboardService;

    public PlayerController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("players", leaderboardService.getTopPlayers(10));
        return "index";
    }

    @PostMapping("/players")
    public String addPlayer(@RequestParam String name, @RequestParam int points) {
        if (name != null && !name.trim().isEmpty() && points >= 0) {
            leaderboardService.addPlayer(name, points);
        }
        return "redirect:/";
    }

    @PostMapping("/players/{id}/update")
    public String updatePoints(@PathVariable Long id, @RequestParam int points) {
        if (points >= 0) {
            try {
                leaderboardService.updatePoints(id, points);
            } catch (IllegalArgumentException ignored) {
                // If the player does not exist, simply return to the leaderboard.
            }
        }
        return "redirect:/";
    }

    @PostMapping("/players/{id}/delete")
    public String deletePlayer(@PathVariable Long id) {
        leaderboardService.deletePlayer(id);
        return "redirect:/";
    }
}
