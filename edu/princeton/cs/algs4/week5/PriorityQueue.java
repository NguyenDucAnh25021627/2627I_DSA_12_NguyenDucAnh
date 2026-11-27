package edu.princeton.cs.algs4.week5;

import java.util.ArrayList;
import java.util.List;

record Data<T> (T data, int priority){}

class PriorityQueue<T> {
    ArrayList<Data<T>> queue = new ArrayList<>();
    public PriorityQueue() {}

    void insert(T data, int x){
        queue.add(new Data<T>(data, x));
    }; 	//  thêm một số vào hàng đợi

    Data<T> deleteMin(){
        int min_priority = 9999999;
        Data<T> current_data = null;
        for (Data<T> data: queue){
            if (data.priority() < min_priority){
                min_priority = data.priority();
                current_data = data;
            }
        }
        return  current_data;
    };    // xóa số nhỏ nhất ra khỏi hàng đợi và trả về số đó.

    static void main() {
        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.insert("Xuan Hoa", 10);
        pq.insert("Duc Anh", 1);
        pq.insert("Duc Bin", 4);
        System.out.println(pq.deleteMin().data());
    }
}
