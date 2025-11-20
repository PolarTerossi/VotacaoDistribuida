package common;

import java.io.Serializable;

/**
 * DTO representing the vote package sent from Client to Server.
 * Contains the voter's identifier and their selected option.
 */
public class VotePackage implements Serializable {

    private static final long serialVersionUID = 2L;

    private final String cpf;
    private final String selectedOption;

    public VotePackage(String cpf, String selectedOption) {
        this.cpf = cpf;
        this.selectedOption = selectedOption;
    }

    public String getCpf() {
        return cpf;
    }

    public String getSelectedOption() {
        return selectedOption;
    }
}