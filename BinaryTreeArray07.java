public class BinaryTreeArray07 {
    Mahasiswa07[] dataMahasiswa;
    int idxLast;

    public BinaryTreeArray07() {
        this.dataMahasiswa = new Mahasiswa07[10];
    }

    void populateData(Mahasiswa07 dataMhs[], int idxLast) {
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }

    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                dataMahasiswa[idxStart].tampilInformasi();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }

    // TugasPraktikum 4 - method add()
    public void add(Mahasiswa07 data) {
        int idx = 0;
        while (idx < dataMahasiswa.length) {
            if (dataMahasiswa[idx] == null) {
                dataMahasiswa[idx] = data;
                if (idx > idxLast) idxLast = idx;
                return;
            } else if (data.ipk < dataMahasiswa[idx].ipk) {
                idx = 2 * idx + 1;
            } else {
                idx = 2 * idx + 2; 
            }
        }
        System.out.println("Array penuh, tidak bisa menambahkan data.");
    }

    // TugasPraktikum 4 - method traversePreOrder()
    void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                dataMahasiswa[idxStart].tampilInformasi();
                traversePreOrder(2 * idxStart + 1);
                traversePreOrder(2 * idxStart + 2);
            }
        }
    }
} 
    

