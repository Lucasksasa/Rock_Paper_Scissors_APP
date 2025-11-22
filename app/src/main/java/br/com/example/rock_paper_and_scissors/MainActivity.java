package br.com.example.rock_paper_and_scissors;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvPlayerScore, tvComputerScore, tvComputerPlay, tvResult;
    private Button btnRock, btnPaper, btnScissors, btnNewRound, btnFinish, btnResetScore;

    private int playerScore = 0;
    private int computerScore = 0;

    private Random random;

    private enum Choice {
        ROCK, PAPER, SCISSORS
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        random = new Random();

        tvPlayerScore = findViewById(R.id.tvPlayerScore);
        tvComputerScore = findViewById(R.id.tvComputerScore);
        tvComputerPlay = findViewById(R.id.tvComputerPlay);
        tvResult = findViewById(R.id.tvResult);

        btnRock = findViewById(R.id.btnRock);
        btnPaper = findViewById(R.id.btnPaper);
        btnScissors = findViewById(R.id.btnScissors);
        btnNewRound = findViewById(R.id.btnNewRound);
        btnFinish = findViewById(R.id.btnFinish);
        btnResetScore = findViewById(R.id.btnResetScore);

        // um listner apenas pras 3 jogadas
        View.OnClickListener playListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Choice playerChoice;

                if (v.getId() == R.id.btnRock) {
                    playerChoice = Choice.ROCK;
                } else if (v.getId() == R.id.btnPaper) {
                    playerChoice = Choice.PAPER;
                } else {
                    playerChoice = Choice.SCISSORS;
                }

                Choice computerChoice = randomComputerChoice();

                tvComputerPlay.setText("Jogada do computador: " + choiceToString(computerChoice));

                String result = decideRound(playerChoice, computerChoice);
                tvResult.setText(result);

                updateScoresOnScreen();
            }
        };

        btnRock.setOnClickListener(playListener);
        btnPaper.setOnClickListener(playListener);
        btnScissors.setOnClickListener(playListener);

        // botao pra um novo jogo e limpar mensagens
        btnNewRound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetRound();
            }
        });

        // finaliza o jogo
        btnFinish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishGame();
            }
        });

        btnResetScore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetScore();
            }
        });


        // inicio do jogo
        updateScoresOnScreen();
        tvComputerPlay.setText("Jogada do computador: -");
        tvResult.setText("");
    }

    private Choice randomComputerChoice() {
        int pick = random.nextInt(3);
        switch (pick) {
            case 0:
                return Choice.ROCK;
            case 1:
                return Choice.PAPER;
            default:
                return Choice.SCISSORS;
        }
    }

    private String choiceToString(Choice choice) {
        switch (choice) {
            case ROCK:
                return "Pedra";
            case PAPER:
                return "Papel";
            default:
                return "Tesoura";
        }
    }

    private String decideRound(Choice player, Choice computer) {
        if (player == computer) {
            return "Empate!";
        }

        boolean playerWins =
                (player == Choice.ROCK && computer == Choice.SCISSORS) ||
                        (player == Choice.SCISSORS && computer == Choice.PAPER) ||
                        (player == Choice.PAPER && computer == Choice.ROCK);

        if (playerWins) {
            playerScore++;
            return "Você venceu!";
        } else {
            computerScore++;
            return "Você perdeu!";
        }
    }

    private void updateScoresOnScreen() {
        tvPlayerScore.setText(String.valueOf(playerScore));
        tvComputerScore.setText(String.valueOf(computerScore));
    }

    private void resetRound() {
        tvComputerPlay.setText("Jogada do computador: -");
        tvResult.setText("");

        btnRock.setEnabled(true);
        btnPaper.setEnabled(true);
        btnScissors.setEnabled(true);
    }

    private void finishGame() {
        String finalMessage;

        if (playerScore > computerScore) {
            finalMessage = "Jogo finalizado — Você venceu!";
        } else if (computerScore > playerScore) {
            finalMessage = "Jogo finalizado — Computador venceu!";
        } else {
            finalMessage = "Jogo finalizado — Empate!";
        }

        tvResult.setText(finalMessage);

        btnRock.setEnabled(false);
        btnPaper.setEnabled(false);
        btnScissors.setEnabled(false);
    }

    // reseta o jogo

    private void resetScore() {
        playerScore = 0;
        computerScore = 0;

        tvPlayerScore.setText("0");
        tvComputerScore.setText("0");

        tvComputerPlay.setText("Jogada do computador: -");
        tvResult.setText("");

        btnRock.setEnabled(true);
        btnPaper.setEnabled(true);
        btnScissors.setEnabled(true);
    }

}

