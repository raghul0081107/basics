class primenumber {
    public static void main(String[] args) {

        for(int n = 501; n <= 1000; n++) {
            boolean prime = true;

            for(int i = 2; i < n; i++) {
                if(n % i == 0) {
                    prime = false;
                    break;
                }
            }

            if(prime) {
                System.out.println("Number is prime: " + n);
                break;
            }
        }
    }
}