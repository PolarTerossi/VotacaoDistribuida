package common;

import java.io.Serializable;
import java.util.List;

/**
 * DTO representing the election data sent from Server to Client.
 * Contains the poll question and the list of available voting options.
 */
public class ElectionData implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String question;
    private final List<String> options;

    public ElectionData(String question, List<String> options) {
        this.question = question;
        this.options = options;
    }

    public String getQuestion() {
        return question;
    }

    public List<String> getOptions() {
        return options;
    }
}