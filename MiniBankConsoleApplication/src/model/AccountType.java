package model;

public enum AccountType {
    SAVING("So du ban dau", "Lai suat nam (vd 0.06)", "Ky han (thang)", "So du toi thieu"),
    CHECKING("So du ban dau", "Han muc thau chi"),
    CREDIT("So du ban dau", "Han muc tin dung", "Du no hien tai"),
    LOAN("So du ban dau", "Tien goc", "Lai suat nam (vd 0.12)", "Ky han (thang)");

    private final String[] prompts;

    AccountType(String... prompts){
        this.prompts = prompts;
    }

    public String[] getPrompts(){
        return prompts.clone();
    }
}
