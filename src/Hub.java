public class Hub<T> {

    private T device;

    public void storeDevice(T item){
        this.device = item;
    }

    public T getDevice(){
        return device;
    }

    public void statusReport(){

        if (device == null){
            System.out.println("EMPTY.");
        }else {
            System.out.println("Stored device:" + device.toString());
        }

    }

}


