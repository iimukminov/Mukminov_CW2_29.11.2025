package ru.kpfu.itis.mukminov.fx.chat.model;

public enum CommandList {
    LIST("list"),
    WEATHER("weather"),
    EXCHANGE("exchange"),
    QUIT("quit"),;

    public String name;

    CommandList(String name) {
        this.name = name;
    }

    public static CommandList fromString(String name) {
        for (CommandList command : CommandList.values()) {
            if (command.name.equals(name.toLowerCase())) {
                return command;
            }
        }
        throw new IllegalArgumentException("Unknown command: " + name);
    }
}
