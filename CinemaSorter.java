// Biletleri seans saatine gore siralamak icin Merge Sort sinifi
public class CinemaSorter {
    // Orijinal diziyi bozmamak icin kopya uzerinde siralama yapiyorum
    public static Ticket[] sortByShowTime(Ticket[] tickets) {
        if (tickets == null || tickets.length <= 1) return tickets;
        Ticket[] copy = new Ticket[tickets.length];
        for (int i = 0; i < tickets.length; i++) copy[i] = tickets[i];
        mergeSort(copy, 0, copy.length - 1);
        return copy;
    }

    // Diziyi ortadan bolup ozyineli siralama
    private static void mergeSort(Ticket[] arr, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    // Iki sirali parcayi HH:mm sirasini koruyarak birlestirme
    private static void merge(Ticket[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        Ticket[] lArr = new Ticket[n1], rArr = new Ticket[n2];
        for (int i = 0; i < n1; i++) lArr[i] = arr[left + i];
        for (int j = 0; j < n2; j++) rArr[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (lArr[i].getShowTime().compareTo(rArr[j].getShowTime()) <= 0) arr[k++] = lArr[i++];
            else arr[k++] = rArr[j++];
        }
        while (i < n1) arr[k++] = lArr[i++];
        while (j < n2) arr[k++] = rArr[j++];
    }
}
