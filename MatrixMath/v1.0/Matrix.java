/*
 * Basic Matrix Handling class
 * Version 1.0
 *
 * I made this code as an auxiliary tool for the linear algebra class I'm taking at the moment.
 * I'm not a mathematician, nor a data scientist.
 * Don't expect outstanding performance from this code.
 * Also, I didn't test it too much. It's likely that there are exceptions and edge cases.
 *
 * Author: Rafael Sabe
 * Email: rafaelmsabe@gmail.com
 */

public class Matrix
{
	private int nRows = 0; 		/*Number of Rows*/
	private int nElements = 0; 	/*Number of Elements per row (aka number of columns)*/

	private double[][] matrix = null;

	public Matrix(int nRows, int nColumns)
	{
		if((nRows > 0) && (nColumns > 0))
		{
			this.nRows = nRows;
			this.nElements = nColumns;
			this.matrix = new double[this.nRows][this.nElements];
		}
	}

	public boolean validate()
	{
		if(this.nRows < 1) return false;
		if(this.nElements < 1) return false;
		if(this.matrix == null) return false;
		if(this.matrix.length != this.nRows) return false;
		if(this.matrix[0].length != this.nElements) return false;

		return true;
	}

	public boolean loadMatrix(double[][] inputMatrix)
	{
		int rowIndex = 0;
		int elementIndex = 0;

		if(!this.validate()) return false;

		if(inputMatrix == null) return false;
		if(inputMatrix.length != this.nRows) return false;
		if(inputMatrix[0].length != this.nElements) return false;

		for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
			for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
				this.matrix[rowIndex][elementIndex] = inputMatrix[rowIndex][elementIndex];

		return true;
	}

	public double[][] copyMatrix()
	{
		double[][] outputMatrix = null;
		int rowIndex = 0;
		int elementIndex = 0;

		if(!this.validate()) return null;

		outputMatrix = new double[this.nRows][this.nElements];

		for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
			for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
				outputMatrix[rowIndex][elementIndex] = this.matrix[rowIndex][elementIndex];

		return outputMatrix;
	}

	public int getRowCount()
	{
		return this.nRows;
	}

	public int getColumnCount()
	{
		return this.nElements;
	}

	public boolean setAllElements(double value)
	{
		int rowIndex = 0;
		int elementIndex = 0;

		if(!this.validate()) return false;

		for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
			for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
				this.matrix[rowIndex][elementIndex] = value;

		return true;
	}

	public boolean clear()
	{
		return this.setAllElements(0.0);
	}

	public boolean setElementByIndex(int rowIndex, int elementIndex, double value)
	{
		if(!this.validate()) return false;

		if((rowIndex < 0) || (rowIndex >= this.nRows)) return false;
		if((elementIndex < 0) || (elementIndex >= this.nElements)) return false;

		this.matrix[rowIndex][elementIndex] = value;

		return true;
	}

	public double getElementByIndex(int rowIndex, int elementIndex)
	{
		if(!this.validate()) return 0.0;

		if((rowIndex < 0) || (rowIndex >= this.nRows)) return 0.0;
		if((elementIndex < 0) || (elementIndex >= this.nElements)) return 0.0;

		return this.matrix[rowIndex][elementIndex];
	}

	public boolean swapRowsByIndex(int rowIndex1, int rowIndex2)
	{
		double aux = 0.0;
		int elementIndex = 0;

		if(!this.validate()) return false;

		if((rowIndex1 < 0) || (rowIndex1 >= this.nRows)) return false;
		if((rowIndex2 < 0) || (rowIndex2 >= this.nRows)) return false;
		if(rowIndex1 == rowIndex2) return false;

		for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
		{
			aux = this.matrix[rowIndex1][elementIndex];
			this.matrix[rowIndex1][elementIndex] = this.matrix[rowIndex2][elementIndex];
			this.matrix[rowIndex2][elementIndex] = aux;
		}

		return true;
	}

	public int getRowPivotIndex(int rowIndex)
	{
		int elementIndex = 0;

		if(!this.validate()) return -1;

		if((rowIndex < 0) || (rowIndex >= this.nRows)) return -1;

		for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
			if(this.matrix[rowIndex][elementIndex] != 0.0)
				return elementIndex;

		return -1;
	}

	public boolean reorderRows()
	{
		double[][] newMatrix = null;
		int[] pivotIndexes = null;
		int[] reorderedRowIndexes = null;
		int rowIndex = 0;
		int elementIndex = 0;
		int nIndex = 0;

		if(!this.validate()) return false;

		newMatrix = new double[this.nRows][this.nElements];
		pivotIndexes = new int[this.nRows];
		reorderedRowIndexes = new int[this.nRows];

		for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
		{
			pivotIndexes[rowIndex] = this.getRowPivotIndex(rowIndex);
			reorderedRowIndexes[rowIndex] = -1;
		}

		/*
		 * Code logic description: make up an ordered list of row indexes by their pivot position. "reorderedRowIndexes"
		 * 
		 * Starting with pivot index 0, start loading the rows with lower pivot indexes into reorderedRowIndexes.
		 */

		/*For each possible element Index (each possible valid pivot index)*/
		for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
		{
			/*For each row in the matrix, if that row's pivot index matches the current element index*/
			for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
			{
				if(pivotIndexes[rowIndex] == elementIndex)
				{
					/*Find the first empty entry in reorderedRowIndexes*/
					for(nIndex = 0; nIndex < this.nRows; nIndex++)
					{
						if(reorderedRowIndexes[nIndex] == -1)
							break;
					}

					if(nIndex == this.nRows) return false; /*Critical Error*/

					/*Add to reorderedRowIndexes the current rowIndex*/
					reorderedRowIndexes[nIndex] = rowIndex;
				}
			}
		}

		/*Now add to reorderedRowIndexes the rows with no pivots (pivotIndex == -1)*/
		for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
		{
			if(pivotIndexes[rowIndex] == -1)
			{
				for(nIndex = 0; nIndex < this.nRows; nIndex++)
				{
					if(reorderedRowIndexes[nIndex] == -1)
						break;
				}

				if(nIndex == this.nRows) return false;

				reorderedRowIndexes[nIndex] = rowIndex;
			}
		}

		for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
			for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
				newMatrix[rowIndex][elementIndex] = this.matrix[reorderedRowIndexes[rowIndex]][elementIndex];

		return this.loadMatrix(newMatrix);
	}

	public boolean reduce()
	{
		int rowIndex = -1;
		int elementIndex = -1;
		int refRowIndex = -1;
		double refValue = 0.0;

		if(!this.validate()) return false;

		if(!this.reorderRows()) return false;

		for(refRowIndex = 0; refRowIndex < this.nRows; refRowIndex++)
		{
			elementIndex = this.getRowPivotIndex(refRowIndex);

			if(elementIndex < 0) continue; /*Row has no pivots, move to next*/

			refValue = this.matrix[refRowIndex][elementIndex];

			/*If pivot != 1, reduce the row to make it become 1*/
			if(refValue != 1.0)
				for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
					this.matrix[refRowIndex][elementIndex] /= refValue;

			for(rowIndex = 0; rowIndex < this.nRows; rowIndex++)
			{
				if(rowIndex == refRowIndex) continue;

				elementIndex = this.getRowPivotIndex(refRowIndex);
				refValue = this.matrix[rowIndex][elementIndex];

				for(elementIndex = 0; elementIndex < this.nElements; elementIndex++)
					this.matrix[rowIndex][elementIndex] -= this.matrix[refRowIndex][elementIndex]*refValue;
			}
		}

		return true;
	}
}

