/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
double* convertTemperature(double celsius, int* returnSize) {
    static double arr[2];
    double kelvin = celsius + 273.15;
    double fahrenheit = celsius * 1.80 + 32.00;
    arr[0] = kelvin;
    arr[1] = fahrenheit;
    *returnSize=2;

    return arr;
}
