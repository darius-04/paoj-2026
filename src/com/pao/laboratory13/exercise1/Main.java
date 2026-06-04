package com.pao.laboratory13.exercise1;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    enum State {
        INIT, AUTH, OPEN, CLOSED
    }

    static class ProtocolEngine {
        private State state = State.INIT;
        private int historyCount = 0;
        public String processCommand(String line) {
            String[] tokens = line.split("\\s+");
            String cmd = tokens[0];

            boolean hasArgs = tokens.length > 1;
            String argString = hasArgs ? String.join(" ", Arrays.copyOfRange(tokens, 1, tokens.length)) : "";

            switch (cmd) {
                case "AUTH":
                    return handleAuth(hasArgs, argString);
                case "OPEN":
                    return handleOpen(hasArgs);
                case "SEND":
                    return handleSend(hasArgs);
                case "BROADCAST":
                    return handleBroadcast(hasArgs);
                case "HISTORY":
                    return handleHistory(hasArgs);
                case "CLOSE":
                    return handleClose(hasArgs);
                default:
                    return "ERR E_PARSE UNKNOWN_COMMAND";
            }
        }

        private String handleAuth(boolean hasArgs, String argString) {
            if (!hasArgs) return "ERR E_PARSE AUTH";
            if (state == State.CLOSED) return "ERR E_STATE CLOSED";

            state = State.AUTH;
            historyCount = 0;
            return "OK AUTH user=" + argString;
        }

        private String handleOpen(boolean hasArgs) {
            if (hasArgs) return "ERR E_PARSE OPEN";
            if (state == State.CLOSED) return "ERR E_STATE CLOSED";
            if (state == State.OPEN) return "ERR E_STATE ALREADY_OPEN";
            if (state == State.INIT) return "ERR E_STATE NOT_OPEN";

            state = State.OPEN;
            return "OK OPEN";
        }

        private String handleSend(boolean hasArgs) {
            if (!hasArgs) return "ERR E_PARSE SEND";
            if (state == State.CLOSED) return "ERR E_STATE CLOSED";
            if (state != State.OPEN) return "ERR E_STATE NOT_OPEN";

            historyCount++;
            return "OK OPEN sent";
        }

        private String handleBroadcast(boolean hasArgs) {
            if (!hasArgs) return "ERR E_PARSE BROADCAST";
            if (state == State.CLOSED) return "ERR E_STATE CLOSED";
            if (state != State.OPEN) return "ERR E_STATE NOT_OPEN";

            historyCount++;
            return "OK OPEN broadcast";
        }

        private String handleHistory(boolean hasArgs) {
            if (hasArgs) return "ERR E_PARSE HISTORY";
            if (state == State.CLOSED) return "ERR E_STATE CLOSED";
            if (state != State.OPEN) return "ERR E_STATE NOT_OPEN";

            return "OK OPEN history=" + historyCount;
        }

        private String handleClose(boolean hasArgs) {
            if (hasArgs) return "ERR E_PARSE CLOSE";
            if (state == State.CLOSED) return "ERR E_STATE CLOSED";
            if (state != State.OPEN) return "ERR E_STATE NOT_OPEN";

            state = State.CLOSED;
            return "OK CLOSED";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int q = scanner.nextInt();
        scanner.nextLine();

        ProtocolEngine engine = new ProtocolEngine();
        int processed = 0;
        while (processed < q && scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            System.out.println(engine.processCommand(line));
            processed++;
        }

        scanner.close();
    }
}