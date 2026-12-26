/**
 * @param {number[][]} intervals
 * @return {number[][]}
 */
var merge = function(arr) {
    arr.sort((a, b) => a[0] - b[0]);
    console.log(arr);


    for(let i = 1; i<arr.length; i++){
        if(arr[i][0] <= arr[i-1][1]){
           arr[i-1][1] = Math.max(arr[i-1][1], arr[i][1]);
            arr.splice(i, 1);
            i--;
        }
    }

    console.log(arr);

    return arr;
};