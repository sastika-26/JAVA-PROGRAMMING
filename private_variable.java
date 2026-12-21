class private_variable {
    private int mark = 90;
    public void displaymark(){
        System.out.println("Student mark:" + mark);
    }
static void main(String[] args) {
    private_variable p = new private_variable();
    p.displaymark();   
}
}

