package com.example.sortingapi.Service;

import com.example.sortingapi.model.DataItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DataService {
    private final List<DataItem> dataList = new ArrayList<>();
    private int nextId = 1;

    public DataItem addData(int value) {
        DataItem item = new DataItem(nextId++, value);
        dataList.add(item);
        return item;
    }

    public List<DataItem> getDataList() {
        return dataList;
    }

    public boolean deleteData(int id) {
        return dataList.removeIf(item -> item.getId() == id);
    }
    public boolean updateData(int id, int value){
        for ( DataItem item : dataList) {
            if(item.getId() == id){
                item.setValue(value);
                return true;
            }
        }
        return false;
    }

    // Bubble Sort
    public List<DataItem> bubbleSort() {
        List<DataItem> sortedList = new ArrayList<>(dataList);
        int n = sortedList.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sortedList.get(j).getValue() > sortedList.get(j + 1).getValue()) {
                    DataItem temp = sortedList.get(j);
                    sortedList.set(j, sortedList.get(j + 1));
                    sortedList.set(j + 1, temp);
                }
            }
        }
        return sortedList;
    }


    // Selection Sort
    public List<DataItem> selectionSort() {
        List<DataItem> sortedList = new ArrayList<>(dataList);
        int n = sortedList.size();
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (sortedList.get(j).getValue() > sortedList.get(maxIndex).getValue()) {
                    maxIndex = j;
                }
            }
            DataItem temp = sortedList.get(i);
            sortedList.set(i, sortedList.get(maxIndex));
            sortedList.set(maxIndex, temp);
        }
        return sortedList;
    }


    // Quick Sort (helper + main)
    public List<DataItem> quickSort() {
        List<DataItem> sortedList = new ArrayList<>(dataList);
        quickSortById(sortedList, 0, sortedList.size() - 1);
        return sortedList;
    }

    private void quickSortById(List<DataItem> list, int low, int high) {
        if (low < high) {
            int pi = partitionById(list, low, high);
            quickSortById(list, low, pi - 1);
            quickSortById(list, pi + 1, high);
        }
    }

    private int partitionById(List<DataItem> list, int low, int high) {
        int pivot = list.get(high).getId();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list.get(j).getId() <= pivot) {
                i++;
                DataItem temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        DataItem temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);
        return i + 1;
    }


    private int partition(List<DataItem> list, int low, int high) {
        int pivot = list.get(high).getValue();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list.get(j).getValue() <= pivot) {
                i++;
                DataItem temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        DataItem temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);
        return i + 1;
    }

}
