/*
 * Basic Matrix Handling class
 * Version 1.0
 *
 * Testing some features of the Matrix class.
 *
 * Author: Rafael Sabe
 * Email: rafaelmsabe@gmail.com
 */

public class Main
{
	public static Matrix matrix1 = new Matrix(4, 5);
	public static Matrix matrix2 = new Matrix(4, 5);
	public static Matrix matrix3 = new Matrix(2, 3);

	public static void main(String[] args)
	{
		matrix1.loadMatrix(new double[][] {
			{1.0, -3.0, 4.0, 9.0, 11.0},
			{0.0, 0.0, 2.0, 7.0, 12.0},
			{0.0, 0.0, 0.0, 0.0, 0.0},
			{0.0, 1.0, 5.0, 6.0, 10.0}
		});

		matrix2.loadMatrix(new double[][] {
			{3.0, 6.0, 0.0, -3.0, 3.0},
			{1.0, 3.0, -1.0, -4.0, -12.0},
			{1.0, -1.0, 1.0, 2.0, 8.0},
			{2.0, 3.0, 0.0, 0.0, 8.0}
		});

		matrix3.loadMatrix(new double[][] {
			{2.0, 2.0, 4.0},
			{3.0, 2.0, 3.0}
		});

		printMatrix(matrix1);

		matrix1.reorderRows();

		printMatrix(matrix1);

		matrix1.reduce();

		printMatrix(matrix1);

		printMatrix(matrix2);

		matrix2.reduce();

		printMatrix(matrix2);

		printMatrix(matrix3);

		matrix3.reduce();

		printMatrix(matrix3);
	}

	public static void printMatrix(Matrix m)
	{
		int nRows = 0;
		int nElements = 0;

		int rowIndex = 0;
		int elementIndex = 0;

		if(m == null) return;
		if(!m.validate()) return;

		nRows = m.getRowCount();
		nElements = m.getColumnCount();

		for(rowIndex = 0; rowIndex < nRows; rowIndex++)
		{
			for(elementIndex = 0; elementIndex < nElements; elementIndex++)
				System.out.print(String.valueOf(m.getElementByIndex(rowIndex, elementIndex)) + "\t");

			System.out.print("\n");
		}

		System.out.print("\n");
	}	
}

