public class MedicalRecord{
    private String diagnosis;
    private boolean vaccinated;

    public MedicalRecord(String diagnosis,boolean vaccinated){
        if (diagnosis== null || diagnosis.isBlank()){
            throw new IllegalArgumentException("diagnosis cant be empty");
        }
        this.diagnosis=diagnosis;
        this.vaccinated=vaccinated;
    }

    public String getDiagnosis(){
        return diagnosis;
    }

    public boolean isVaccinated() {
        return vaccinated;
    }

    public void setDiagnosis(String diagnosis){
        if (diagnosis == null || diagnosis.isBlank()){
            throw new IllegalArgumentException("diagnosis cant be empty");
        }
        this.diagnosis=diagnosis;
    }
    public void setVaccinated(boolean vaccinated){
        this.vaccinated=vaccinated;
    }
    public String describe(){
        return "diagnosis: "+diagnosis+ " vaccinated: "+vaccinated;
    }
}
