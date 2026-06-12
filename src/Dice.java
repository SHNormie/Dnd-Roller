public class Dice  {
        public int roll(int max){
            return (int) Math.floor(Math.random() * max + 1);
        }
    }
