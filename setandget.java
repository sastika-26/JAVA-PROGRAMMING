class setstd{
    private String name;
    private int marks;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setMarks(int marks){
        if(marks>0 && marks<=100){
            this.marks=marks;
        }else{
            System.out.println("invalid");
        }
    }
    public int getMarks(){
        return marks;
    }
    public static void main(String[] args) {
        setstd s =new setstd();
        s.setName("anu");
        s.setMarks(90);
        System.out.println("name:"+s.getName());
        System.out.println("marks:"+s.getMarks());
    } 
}