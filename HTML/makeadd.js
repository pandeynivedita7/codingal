function makeMiddle(nums) {
    let mid = nums.length / 2;
    return [nums[mid - 1], nums[mid]];
}



function plusTwo(a, b) {
    return a.concat(b);
}


function swapEnds(nums) {
    let temp = nums[0];
    nums[0] = nums[nums.length - 1];
    nums[nums.length - 1] = temp;
    return nums;
}


function unlucky1(nums) {
    let n = nums.length;

    return (nums[0] === 1 && nums[1] === 3) ||
           (nums[1] === 1 && nums[2] === 3) ||
           (nums[n - 2] === 1 && nums[n - 1] === 3);
}

function front11(a, b) {
    return a.slice(0, 1).concat(b.slice(0, 1));
}

function front11(a, b) {
    let result = [];

    if (a.length > 0) {
        result.push(a[0]);
    }

    if (b.length > 0) {
        result.push(b[0]);
    }

    return result;
}